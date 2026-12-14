package org.hcc.nextproject;
import java.util.*;
import java.time.Instant;
import java.security.*;
import java.security.interfaces.RSAPublicKey;
import java.security.interfaces.RSAPrivateKey;
import com.nimbusds.jose.jwk.*;
import com.nimbusds.jose.jwk.source.ImmutableJWKSet;
import tools.jackson.databind.*;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.*;
import org.springframework.context.annotation.*;
import org.springframework.test.context.*;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.security.oauth2.jose.jws.SignatureAlgorithm;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.http.MediaType;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@SpringBootTest @AutoConfigureMockMvc @ActiveProfiles("test") @Import(ApiTests.Tokens.class)
class ApiTests {
 static final String INSTITUTION="a5bbb209-9809-5982-b8a2-293ab3fd986b",ISSUER="https://identity.example.invalid/realms/test";
 static final RSAKey KEY=key();
 static RSAKey key(){try{var generator=KeyPairGenerator.getInstance("RSA");generator.initialize(2048);var pair=generator.generateKeyPair();return new RSAKey.Builder((RSAPublicKey)pair.getPublic()).privateKey((RSAPrivateKey)pair.getPrivate()).keyID("synthetic-key").build();}catch(Exception e){throw new IllegalStateException(e);}}
 @TestConfiguration static class Tokens {@Bean JwtDecoder jwtDecoder() throws Exception{var decoder=NimbusJwtDecoder.withPublicKey(KEY.toRSAPublicKey()).build();decoder.setJwtValidator(SecurityConfiguration.validators(ISSUER,"nextproject-api"));return decoder;}}
 @Autowired MockMvc mvc;@Autowired ObjectMapper json;@Autowired JdbcTemplate db;
 String token(String client,String scope,String...roles){var encoder=new NimbusJwtEncoder(new ImmutableJWKSet<>(new JWKSet(KEY)));var claims=JwtClaimsSet.builder().issuer(ISSUER).subject("synthetic-actor").audience(List.of("nextproject-api")).issuedAt(Instant.now()).expiresAt(Instant.now().plusSeconds(600)).claim("azp",client).claim("institution_id",scope).claim("realm_access",Map.of("roles",List.of(roles))).build();return encoder.encode(JwtEncoderParameters.from(JwsHeader.with(SignatureAlgorithm.RS256).build(),claims)).getTokenValue();}
 static final java.util.concurrent.atomic.AtomicInteger sourceVersion=new java.util.concurrent.atomic.AtomicInteger(2);
 static com.sun.net.httpserver.HttpServer server;static final java.util.concurrent.atomic.AtomicInteger sourceStatus=new java.util.concurrent.atomic.AtomicInteger(200);static final java.util.concurrent.atomic.AtomicInteger sourceCalls=new java.util.concurrent.atomic.AtomicInteger();
 @DynamicPropertySource static void source(DynamicPropertyRegistry properties)throws Exception{server=com.sun.net.httpserver.HttpServer.create(new java.net.InetSocketAddress("127.0.0.1",0),0);server.createContext("/api/nextvoice/integration/feedback/",exchange->{sourceCalls.incrementAndGet();String id=exchange.getRequestURI().getPath().substring(exchange.getRequestURI().getPath().lastIndexOf('/')+1);byte[] body=("{\"feedbackId\":\""+id+"\",\"institutionId\":\""+INSTITUTION+"\",\"version\":"+sourceVersion.get()+"}").getBytes(java.nio.charset.StandardCharsets.UTF_8);exchange.sendResponseHeaders(sourceStatus.get(),body.length);exchange.getResponseBody().write(body);exchange.close();});server.start();properties.add("nextvoice-url",()->"http://127.0.0.1:"+server.getAddress().getPort());}
 @AfterAll static void stop(){server.stop(0);}
 @BeforeEach void clean(){db.update("delete from project_feedback_links");db.update("delete from projects");sourceStatus.set(200);sourceVersion.set(2);sourceCalls.set(0);}
 String operator(){return token("nextlife-web",INSTITUTION,"nextproject.view","nextproject.create","nextproject.update");}
 Map<String,Object> draft(UUID feedback){return Map.of("title","Synthetic transformation","problem","A structural problem requiring transformation.","baseline","Baseline to be measured","expectedBenefit","Improved access for participants","feedbackId",feedback,"reason","The feedback identifies the project's underlying need.");}
 @Test void manualProjectExportIsStableAuthorizedAndContainsNoRawFeedback()throws Exception{
  var body=new HashMap<String,Object>(draft(UUID.randomUUID()));body.remove("feedbackId");
  String created=mvc.perform(post("/api/nextproject/projects").header("Authorization","Bearer "+operator()).header("Idempotency-Key",UUID.randomUUID()).contentType(MediaType.APPLICATION_JSON).content(json.writeValueAsString(body)))
    .andExpect(status().isCreated()).andReturn().getResponse().getContentAsString();
  String id=json.readTree(created).get("id").asText();String path="/api/nextproject/projects/"+id+"/factory-export";
  String first=mvc.perform(get(path).header("Authorization","Bearer "+operator())).andExpect(status().isOk())
    .andExpect(jsonPath("$.project.origin").value("MANUAL")).andExpect(jsonPath("$.project.creation_origin").value("MANUAL")).andExpect(jsonPath("$.project.creation_reason").value(body.get("reason"))).andReturn().getResponse().getContentAsString();
  String second=mvc.perform(get(path).header("Authorization","Bearer "+operator())).andExpect(status().isOk()).andReturn().getResponse().getContentAsString();
  assertEquals(json.readTree(first).get("sourceDigest"),json.readTree(second).get("sourceDigest"));
  assertEquals(0,db.queryForObject("select count(*) from project_feedback_links",Integer.class));
  int before=sourceCalls.get();
  mvc.perform(post("/api/nextproject/projects/"+id+"/feedback").header("Authorization","Bearer "+operator()).contentType(MediaType.APPLICATION_JSON).content(json.writeValueAsString(Map.of("reason","Missing feedback id must be rejected.")))).andExpect(status().isBadRequest());
  assertEquals(before,sourceCalls.get());
  var feedback=UUID.randomUUID();
  mvc.perform(post("/api/nextproject/projects/"+id+"/feedback").header("Authorization","Bearer "+operator()).contentType(MediaType.APPLICATION_JSON).content(json.writeValueAsString(Map.of("feedbackId",feedback,"reason","Verified supporting feedback.")))).andExpect(status().isOk());
  String linked=mvc.perform(get(path).header("Authorization","Bearer "+operator())).andExpect(status().isOk()).andExpect(jsonPath("$.project.origin").value("NEXTVOICE")).andExpect(jsonPath("$.project.creation_origin").value("MANUAL")).andExpect(jsonPath("$.project.feedbackRefs[0].feedback_id").value(feedback.toString())).andReturn().getResponse().getContentAsString();
  assertNotEquals(json.readTree(first).get("sourceDigest"),json.readTree(linked).get("sourceDigest"));
  mvc.perform(get(path).header("Authorization","Bearer "+token("nextlife-web",UUID.randomUUID().toString(),"nextproject.view"))).andExpect(status().isForbidden());
 }
 @Test void analysisCardRevalidatesTheNextVoiceSourceAndNeverSilentlyRebases()throws Exception{
  UUID feedbackId=UUID.randomUUID();
  String authorization="Bearer "+operator();
  String created=mvc.perform(post("/api/nextproject/projects").header("Authorization",authorization)
    .header("Idempotency-Key",UUID.randomUUID()).contentType(MediaType.APPLICATION_JSON)
    .content(json.writeValueAsString(draft(feedbackId)))).andExpect(status().isCreated())
    .andReturn().getResponse().getContentAsString();
  String project=json.readTree(created).get("id").asText();
  String root="/api/nextproject/projects/"+project+"/analysis-sources/";
  String card=root+feedbackId;
  assertEquals(1,sourceCalls.get());
  mvc.perform(get(card)).andExpect(status().isUnauthorized());
  mvc.perform(get(card).header("Authorization","Bearer "+token("nextlife-web",UUID.randomUUID().toString(),"nextproject.view"))).andExpect(status().isForbidden());
  mvc.perform(get(root+UUID.randomUUID()).header("Authorization",authorization)).andExpect(status().isNotFound());
  assertEquals(1,sourceCalls.get());
  mvc.perform(get(card).header("Authorization",authorization)).andExpect(status().isOk())
    .andExpect(header().string("Cache-Control","no-store"))
    .andExpect(jsonPath("$.state").value("VERIFIED")).andExpect(jsonPath("$.feedbackId").value(feedbackId.toString()))
    .andExpect(jsonPath("$.linkedVersion").value(2)).andExpect(jsonPath("$.currentVersion").value(2))
    .andExpect(jsonPath("$.reason").isString());
  sourceVersion.set(3);
  mvc.perform(get(card).header("Authorization",authorization)).andExpect(status().isOk())
    .andExpect(jsonPath("$.state").value("CHANGED")).andExpect(jsonPath("$.linkedVersion").value(2))
    .andExpect(jsonPath("$.currentVersion").value(3));
  assertEquals(2L,db.queryForObject("select source_version from project_feedback_links",Long.class));
  for(int code:List.of(401,403,404,503)){
   sourceStatus.set(code);
   mvc.perform(get(card).header("Authorization",authorization)).andExpect(status().isOk())
     .andExpect(jsonPath("$.state").value(code==503?"UNAVAILABLE":"RESTRICTED"))
     .andExpect(jsonPath("$.feedbackId").doesNotExist()).andExpect(jsonPath("$.reason").doesNotExist())
     .andExpect(jsonPath("$.currentVersion").doesNotExist());
  }
  sourceStatus.set(200);sourceVersion.set(1);
  mvc.perform(get(card).header("Authorization",authorization)).andExpect(status().isOk())
    .andExpect(jsonPath("$.state").value("UNAVAILABLE")).andExpect(jsonPath("$.feedbackId").doesNotExist());
 }
 @Test void advertisesDraftCapabilityOnlyToAnAuthorizedViewer()throws Exception{
  mvc.perform(get("/api/nextproject/capabilities")).andExpect(status().isUnauthorized());
  mvc.perform(get("/api/nextproject/capabilities").header("Authorization","Bearer "+operator()))
    .andExpect(status().isOk()).andExpect(jsonPath("$.developmentDraftVersion").value(1))
    .andExpect(jsonPath("$.supportedDevelopmentPaths[0]").value("NEXTDEVELOPER"));
 }
 @Test void developmentSelectionRemainsDraftAndIsExportedWithStableDigest()throws Exception{
  var candidate=new HashMap<String,Object>(draft(UUID.randomUUID()));candidate.remove("feedbackId");
  candidate.put("development",Map.of("path","NEXTDEVELOPER","moduleName","NextExample"));
  String authorization="Bearer "+operator();
  UUID key=UUID.randomUUID();String body=json.writeValueAsString(candidate);
  String created=mvc.perform(post("/api/nextproject/projects").header("Authorization",authorization)
    .header("Idempotency-Key",key).contentType(MediaType.APPLICATION_JSON).content(body))
    .andExpect(status().isCreated()).andExpect(jsonPath("$.status").value("DRAFT"))
    .andExpect(jsonPath("$.development.moduleName").value("NextExample")).andReturn().getResponse().getContentAsString();
  String id=json.readTree(created).get("id").asText(), path="/api/nextproject/projects/"+id+"/factory-export";
  String first=mvc.perform(get(path).header("Authorization",authorization)).andExpect(status().isOk())
    .andExpect(jsonPath("$.project.development.path").value("NEXTDEVELOPER"))
    .andExpect(jsonPath("$.project.development.moduleName").value("NextExample")).andReturn().getResponse().getContentAsString();
  String replay=mvc.perform(get(path).header("Authorization",authorization)).andExpect(status().isOk())
    .andReturn().getResponse().getContentAsString();
  assertEquals(json.readTree(first).get("sourceDigest"),json.readTree(replay).get("sourceDigest"));
  mvc.perform(post("/api/nextproject/projects").header("Authorization",authorization)
    .header("Idempotency-Key",key).contentType(MediaType.APPLICATION_JSON).content(body)).andExpect(status().isOk());
  candidate.put("development",Map.of("path","NEXTDEVELOPER","moduleName","NextOther"));
  mvc.perform(post("/api/nextproject/projects").header("Authorization",authorization)
    .header("Idempotency-Key",key).contentType(MediaType.APPLICATION_JSON).content(json.writeValueAsString(candidate)))
    .andExpect(status().isConflict());
  mvc.perform(get(path).header("Authorization","Bearer "+token("nextlife-web",UUID.randomUUID().toString(),"nextproject.view")))
    .andExpect(status().isForbidden());
 }
 @Test void rejectsNonModuleTargetsAndUnknownDevelopmentPaths()throws Exception{
  var candidate=new HashMap<String,Object>(draft(UUID.randomUUID()));candidate.remove("feedbackId");
  for(var target:List.of(Map.of("path","NEXTDEVELOPER","moduleName","https://example.invalid"),
       Map.of("path","PUBLISH","moduleName","NextExample"),Map.of("path","NEXTDEVELOPER"))){
   candidate.put("development",target);
   mvc.perform(post("/api/nextproject/projects").header("Authorization","Bearer "+operator())
     .header("Idempotency-Key",UUID.randomUUID()).contentType(MediaType.APPLICATION_JSON).content(json.writeValueAsString(candidate)))
     .andExpect(status().isBadRequest());
  }
  assertEquals(0,db.queryForObject("select count(*) from projects",Integer.class));
 }
 @Test void originalDraftFingerprintAndExportRemainCompatibleWhenSelectionOmitted()throws Exception{
  var draftBody=new LinkedHashMap<String,Object>();
  draftBody.put("title","Synthetic existing project");draftBody.put("problem","Existing problem definition for the unit test.");
  draftBody.put("baseline","Initial baseline");draftBody.put("expectedBenefit","Expected human benefit");
  draftBody.put("feedbackId",null);draftBody.put("reason","Sufficient existing rationale.");
  var actor="Bearer "+operator();var key=UUID.randomUUID();String payload=json.writeValueAsString(draftBody);
  var expected=HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(json.writeValueAsBytes(draftBody)));
  var created=mvc.perform(post("/api/nextproject/projects").header("Authorization",actor)
    .header("Idempotency-Key",key).contentType(MediaType.APPLICATION_JSON).content(payload))
    .andExpect(status().isCreated()).andExpect(jsonPath("$.development").doesNotExist()).andReturn().getResponse().getContentAsString();
  assertEquals(expected,db.queryForObject("select fingerprint from projects",String.class));
  String id=json.readTree(created).get("id").asText();
  mvc.perform(get("/api/nextproject/projects/"+id+"/factory-export").header("Authorization",actor))
    .andExpect(status().isOk()).andExpect(jsonPath("$.project.development").doesNotExist());
  mvc.perform(post("/api/nextproject/projects").header("Authorization",actor)
    .header("Idempotency-Key",key).contentType(MediaType.APPLICATION_JSON).content(payload)).andExpect(status().isOk());
 }
 @Test void authenticatedRoleAndInstitutionScopeAreRequired()throws Exception{mvc.perform(get("/api/nextproject/projects")).andExpect(status().isUnauthorized());mvc.perform(get("/api/nextproject/projects").header("Authorization","Bearer "+token("nextlife-web",UUID.randomUUID().toString(),"nextproject.view"))).andExpect(status().isForbidden());mvc.perform(get("/api/nextproject/projects").header("Authorization","Bearer "+token("nextlife-web",INSTITUTION))).andExpect(status().isForbidden());}
 @Test void projectCandidateCreationIsIdempotentAndLinksVerifiedSource()throws Exception{UUID key=UUID.randomUUID(),feedback=UUID.randomUUID();String body=json.writeValueAsString(draft(feedback));String first=mvc.perform(post("/api/nextproject/projects").header("Authorization","Bearer "+operator()).header("Idempotency-Key",key).contentType(MediaType.APPLICATION_JSON).content(body)).andExpect(status().isCreated()).andExpect(jsonPath("$.status").value("DRAFT")).andReturn().getResponse().getContentAsString();mvc.perform(post("/api/nextproject/projects").header("Authorization","Bearer "+operator()).header("Idempotency-Key",key).contentType(MediaType.APPLICATION_JSON).content(body)).andExpect(status().isOk()).andExpect(jsonPath("$.id").value(json.readTree(first).get("id").asText()));assertEquals(1,db.queryForObject("select count(*) from projects",Integer.class));assertEquals(1,db.queryForObject("select count(*) from project_feedback_links",Integer.class));mvc.perform(post("/api/nextproject/projects").header("Authorization","Bearer "+operator()).header("Idempotency-Key",key).contentType(MediaType.APPLICATION_JSON).content(json.writeValueAsString(draft(UUID.randomUUID())))).andExpect(status().isConflict());}
 @Test void unavailableOrUnauthorizedSourceDoesNotCreateProject()throws Exception{for(int code:List.of(403,503)){sourceStatus.set(code);mvc.perform(post("/api/nextproject/projects").header("Authorization","Bearer "+operator()).header("Idempotency-Key",UUID.randomUUID()).contentType(MediaType.APPLICATION_JSON).content(json.writeValueAsString(draft(UUID.randomUUID())))).andExpect(status().is(code==403?403:503));}assertEquals(0,db.queryForObject("select count(*) from projects",Integer.class));}
 @Test void existingProjectLinkNeedsUpdatePermissionAndDoesNotDuplicate()throws Exception{String body=json.writeValueAsString(draft(UUID.randomUUID()));var result=json.readTree(mvc.perform(post("/api/nextproject/projects").header("Authorization","Bearer "+operator()).header("Idempotency-Key",UUID.randomUUID()).contentType(MediaType.APPLICATION_JSON).content(body)).andExpect(status().isCreated()).andReturn().getResponse().getContentAsString());String path="/api/nextproject/projects/"+result.get("id").asText()+"/feedback";String link=json.writeValueAsString(Map.of("feedbackId",UUID.randomUUID(),"reason","Another case with the same structural cause."));mvc.perform(post(path).header("Authorization","Bearer "+token("nextlife-web",INSTITUTION,"nextproject.view")).contentType(MediaType.APPLICATION_JSON).content(link)).andExpect(status().isForbidden());for(int i=0;i<2;i++)mvc.perform(post(path).header("Authorization","Bearer "+operator()).contentType(MediaType.APPLICATION_JSON).content(link)).andExpect(status().isOk());assertEquals(2,db.queryForObject("select count(*) from project_feedback_links",Integer.class));}
}
