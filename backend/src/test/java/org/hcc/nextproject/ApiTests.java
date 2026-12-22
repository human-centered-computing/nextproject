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
 static com.sun.net.httpserver.HttpServer server;static final java.util.concurrent.atomic.AtomicInteger sourceStatus=new java.util.concurrent.atomic.AtomicInteger(200);static final java.util.concurrent.atomic.AtomicInteger sourceCalls=new java.util.concurrent.atomic.AtomicInteger();
 @DynamicPropertySource static void source(DynamicPropertyRegistry properties)throws Exception{server=com.sun.net.httpserver.HttpServer.create(new java.net.InetSocketAddress("127.0.0.1",0),0);server.createContext("/api/nextvoice/integration/feedback/",exchange->{sourceCalls.incrementAndGet();String id=exchange.getRequestURI().getPath().substring(exchange.getRequestURI().getPath().lastIndexOf('/')+1);byte[] body=("{\"feedbackId\":\""+id+"\",\"institutionId\":\""+INSTITUTION+"\",\"version\":2}").getBytes(java.nio.charset.StandardCharsets.UTF_8);exchange.sendResponseHeaders(sourceStatus.get(),body.length);exchange.getResponseBody().write(body);exchange.close();});server.createContext("/api/nextvoice/integration/projects/",exchange->{sourceCalls.incrementAndGet();
  byte[] body=("[{\"feedbackId\":\"00000000-0000-4000-8000-000000000001\",\"sourceVersion\":2,\"createdAt\":\"2026-12-22T00:00:00Z\",\"description\":\"not shared\"}]").getBytes(java.nio.charset.StandardCharsets.UTF_8);
  exchange.sendResponseHeaders(sourceStatus.get(),body.length);exchange.getResponseBody().write(body);exchange.close();});server.start();properties.add("nextvoice-url",()->"http://127.0.0.1:"+server.getAddress().getPort());}
 @AfterAll static void stop(){server.stop(0);}
 @BeforeEach void clean(){db.update("delete from project_support_plans");db.update("delete from project_nextvoice_evidence");db.update("delete from project_stage_changes");db.update("delete from project_feedback_links");db.update("delete from projects");sourceStatus.set(200);sourceCalls.set(0);}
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
 @Test void authenticatedRoleAndInstitutionScopeAreRequired()throws Exception{mvc.perform(get("/api/nextproject/projects")).andExpect(status().isUnauthorized());mvc.perform(get("/api/nextproject/projects").header("Authorization","Bearer "+token("nextlife-web",UUID.randomUUID().toString(),"nextproject.view"))).andExpect(status().isForbidden());mvc.perform(get("/api/nextproject/projects").header("Authorization","Bearer "+token("nextlife-web",INSTITUTION))).andExpect(status().isForbidden());}
 @Test void projectCandidateCreationIsIdempotentAndLinksVerifiedSource()throws Exception{UUID key=UUID.randomUUID(),feedback=UUID.randomUUID();String body=json.writeValueAsString(draft(feedback));String first=mvc.perform(post("/api/nextproject/projects").header("Authorization","Bearer "+operator()).header("Idempotency-Key",key).contentType(MediaType.APPLICATION_JSON).content(body)).andExpect(status().isCreated()).andExpect(jsonPath("$.status").value("DRAFT")).andReturn().getResponse().getContentAsString();mvc.perform(post("/api/nextproject/projects").header("Authorization","Bearer "+operator()).header("Idempotency-Key",key).contentType(MediaType.APPLICATION_JSON).content(body)).andExpect(status().isOk()).andExpect(jsonPath("$.id").value(json.readTree(first).get("id").asText()));assertEquals(1,db.queryForObject("select count(*) from projects",Integer.class));assertEquals(1,db.queryForObject("select count(*) from project_feedback_links",Integer.class));mvc.perform(post("/api/nextproject/projects").header("Authorization","Bearer "+operator()).header("Idempotency-Key",key).contentType(MediaType.APPLICATION_JSON).content(json.writeValueAsString(draft(UUID.randomUUID())))).andExpect(status().isConflict());}
 @Test void unavailableOrUnauthorizedSourceDoesNotCreateProject()throws Exception{for(int code:List.of(403,503)){sourceStatus.set(code);mvc.perform(post("/api/nextproject/projects").header("Authorization","Bearer "+operator()).header("Idempotency-Key",UUID.randomUUID()).contentType(MediaType.APPLICATION_JSON).content(json.writeValueAsString(draft(UUID.randomUUID())))).andExpect(status().is(code==403?403:503));}assertEquals(0,db.queryForObject("select count(*) from projects",Integer.class));}
 @Test void existingProjectLinkNeedsUpdatePermissionAndDoesNotDuplicate()throws Exception{String body=json.writeValueAsString(draft(UUID.randomUUID()));var result=json.readTree(mvc.perform(post("/api/nextproject/projects").header("Authorization","Bearer "+operator()).header("Idempotency-Key",UUID.randomUUID()).contentType(MediaType.APPLICATION_JSON).content(body)).andExpect(status().isCreated()).andReturn().getResponse().getContentAsString());String path="/api/nextproject/projects/"+result.get("id").asText()+"/feedback";String link=json.writeValueAsString(Map.of("feedbackId",UUID.randomUUID(),"reason","Another case with the same structural cause."));mvc.perform(post(path).header("Authorization","Bearer "+token("nextlife-web",INSTITUTION,"nextproject.view")).contentType(MediaType.APPLICATION_JSON).content(link)).andExpect(status().isForbidden());for(int i=0;i<2;i++)mvc.perform(post(path).header("Authorization","Bearer "+operator()).contentType(MediaType.APPLICATION_JSON).content(link)).andExpect(status().isOk());assertEquals(2,db.queryForObject("select count(*) from project_feedback_links",Integer.class));}
 @Test void evidencePinsVerifiedSourceVersionWithoutExposingFeedbackOrActor()throws Exception{
  UUID feedback=UUID.randomUUID();
  String response=mvc.perform(post("/api/nextproject/projects").header("Authorization","Bearer "+operator())
      .header("Idempotency-Key",UUID.randomUUID()).contentType(MediaType.APPLICATION_JSON).content(json.writeValueAsString(draft(feedback))))
      .andExpect(status().isCreated()).andReturn().getResponse().getContentAsString();
  String project="/api/nextproject/projects/"+json.readTree(response).get("id").asText();
  String endpoint=project+"/feedback/"+feedback+"/evidence";
  mvc.perform(put(project+"/feedback/"+UUID.randomUUID()+"/evidence").header("Authorization","Bearer "+operator())).andExpect(status().isNotFound());
  mvc.perform(put(endpoint).header("Authorization","Bearer "+token("nextlife-web",INSTITUTION,"nextproject.view"))).andExpect(status().isForbidden());
  sourceStatus.set(403);
  mvc.perform(put(endpoint).header("Authorization","Bearer "+operator())).andExpect(status().isForbidden());
  sourceStatus.set(200);
  String first=mvc.perform(put(endpoint).header("Authorization","Bearer "+operator())).andExpect(status().isOk())
      .andExpect(jsonPath("$.sourceVersion").value(2)).andExpect(jsonPath("$.feedbackId").doesNotExist())
      .andExpect(jsonPath("$.createdBy").doesNotExist()).andReturn().getResponse().getContentAsString();
  mvc.perform(put(endpoint).header("Authorization","Bearer "+operator())).andExpect(status().isOk())
      .andExpect(jsonPath("$.id").value(json.readTree(first).get("id").asText()));
  mvc.perform(get(project).header("Authorization","Bearer "+operator())).andExpect(status().isOk())
      .andExpect(jsonPath("$.nextVoiceEvidence.length()").value(1)).andExpect(jsonPath("$.nextVoiceEvidence[0].sourceVersion").value(2));
 }
 UUID stageProject(UUID institution){
  var id=UUID.randomUUID();
  db.update("insert into projects(id,institution_id,created_by,request_key,fingerprint,title,problem,baseline,expected_benefit,created_at) values(?,?,?,?,?,?,?,?,?,?)",
      id,institution,"synthetic-actor",UUID.randomUUID(),"0".repeat(64),"Synthetic Stage","Synthetic problem","Baseline","Expected benefit",java.sql.Timestamp.from(Instant.now()));
  return id;
 }
 org.springframework.test.web.servlet.ResultActions move(UUID id,String jwt,String body)throws Exception{
  var request=put("/api/nextproject/projects/"+id+"/stage").contentType(MediaType.APPLICATION_JSON).content(body);
  if(jwt!=null)request.header("Authorization","Bearer "+jwt);
  return mvc.perform(request);
 }
 String moveBody(String stage,long version) {
  return json.writeValueAsString(Map.of("stage",stage,"expectedVersion",version));
 }
 @Test void stageIsOneSavedValueAndMovesBothWaysWithAudit()throws Exception{
  var id=stageProject(UUID.fromString(INSTITUTION));
  var auth=operator();
  String path="/api/nextproject/projects/"+id;
  mvc.perform(get(path).header("Authorization","Bearer "+auth)).andExpect(status().isOk())
     .andExpect(jsonPath("$.stage").value("REQUEST")).andExpect(jsonPath("$.stageVersion").value(0));
  mvc.perform(get("/api/nextproject/projects").header("Authorization","Bearer "+auth)).andExpect(status().isOk())
     .andExpect(jsonPath("$[0].stage").value("REQUEST")).andExpect(jsonPath("$[0].stageVersion").value(0));
  long version=0;
  for(String stage:List.of("ANALYSIS","DESIGN","DEVELOPMENT","TEST","HUMAN_REVIEW","RELEASE","DESIGN","REQUEST")){
   move(id,auth,moveBody(stage,version)).andExpect(status().isOk()).andExpect(jsonPath("$.projectId").value(id.toString()))
    .andExpect(jsonPath("$.stage").value(stage)).andExpect(jsonPath("$.stageVersion").value(++version));
  }
  move(id,auth,moveBody("REQUEST",8)).andExpect(status().isOk()).andExpect(jsonPath("$.stageVersion").value(8));
  var audit=db.queryForList("select institution_id,version,previous_stage,new_stage,actor_subject,changed_at from project_stage_changes where project_id=? order by version",id);
  assertEquals(8,audit.size());assertEquals("RELEASE",audit.get(6).get("previous_stage"));assertEquals("DESIGN",audit.get(6).get("new_stage"));
  assertEquals("synthetic-actor",audit.getLast().get("actor_subject"));assertEquals(INSTITUTION,audit.getLast().get("institution_id").toString());
  assertNotNull(audit.getLast().get("changed_at"));assertEquals(0,sourceCalls.get());
  mvc.perform(get(path).header("Authorization","Bearer "+auth)).andExpect(status().isOk())
      .andExpect(jsonPath("$.stage").value("REQUEST")).andExpect(jsonPath("$.stageVersion").value(8))
      .andExpect(jsonPath("$.status").value("DRAFT"));
 }
 @Test void stageRejectsInvalidStaleUnauthorizedOrCrossInstitutionWrites()throws Exception{
  var id=stageProject(UUID.fromString(INSTITUTION));
  var otherId=stageProject(UUID.randomUUID());
  var body=moveBody("ANALYSIS",0);
  move(id,null,body).andExpect(status().isUnauthorized());
  move(id,token("nextlife-web",INSTITUTION,"nextproject.view"),body).andExpect(status().isForbidden());
  move(id,token("nextlife-web",INSTITUTION,"nextproject.update"),body).andExpect(status().isForbidden());
  move(id,token("nextlife-web",UUID.randomUUID().toString(),"nextproject.view","nextproject.update"),body).andExpect(status().isForbidden());
  move(otherId,operator(),body).andExpect(status().isNotFound());
  move(UUID.randomUUID(),operator(),body).andExpect(status().isNotFound());
  move(id,operator(),moveBody("INVALID",0)).andExpect(status().isBadRequest());
  move(id,operator(),moveBody("ANALYSIS",-1)).andExpect(status().isBadRequest());
  move(id,operator(),"{\"stage\":\"ANALYSIS\"}").andExpect(status().isBadRequest());
  move(id,operator(),"{\"stage\":0,\"expectedVersion\":0}").andExpect(status().isBadRequest());
  move(id,operator(),body).andExpect(status().isOk());
  move(id,operator(),moveBody("RELEASE",0)).andExpect(status().isConflict())
    .andExpect(jsonPath("$.detail").value("project_stage_version_conflict"));
  assertEquals(1,db.queryForObject("select count(*) from project_stage_changes",Integer.class));
  assertEquals("ANALYSIS",db.queryForObject("select stage from projects where id=?",String.class,id));
  assertEquals("REQUEST",db.queryForObject("select stage from projects where id=?",String.class,otherId));
 }
 @Test void stageConcurrentRequestsWithSameVersionCommitOnlyOne()throws Exception{
  var id=stageProject(UUID.fromString(INSTITUTION));
  var jwt=operator();
  var gate=new java.util.concurrent.CountDownLatch(1);
  try(var pool=java.util.concurrent.Executors.newFixedThreadPool(2)){
   java.util.concurrent.Callable<Integer> analysis=()->{gate.await();return move(id,jwt,moveBody("ANALYSIS",0)).andReturn().getResponse().getStatus();};
   java.util.concurrent.Callable<Integer> design=()->{gate.await();return move(id,jwt,moveBody("DESIGN",0)).andReturn().getResponse().getStatus();};
   var one=pool.submit(analysis);var two=pool.submit(design);gate.countDown();
   assertEquals(Set.of(200,409),Set.of(one.get(10,java.util.concurrent.TimeUnit.SECONDS),two.get(10,java.util.concurrent.TimeUnit.SECONDS)));
  }
  assertEquals(1,db.queryForObject("select stage_version from projects where id=?",Long.class,id));
  assertEquals(1,db.queryForObject("select count(*) from project_stage_changes where project_id=?",Integer.class,id));
 }

 org.springframework.test.web.servlet.ResultActions execution(UUID id,String jwt,String body)throws Exception{
  var request=put("/api/nextproject/projects/"+id+"/execution").contentType(MediaType.APPLICATION_JSON).content(body);
  if(jwt!=null)request.header("Authorization","Bearer "+jwt);
  return mvc.perform(request);
 }
 @Test void executionSettingsDoNotMoveOrAuditTheStage()throws Exception {
  var id=stageProject(UUID.fromString(INSTITUTION));
  String auth=operator(), path="/api/nextproject/projects/"+id;
  mvc.perform(get(path).header("Authorization","Bearer "+auth)).andExpect(status().isOk())
    .andExpect(jsonPath("$.executionMode").value("UNDECIDED")).andExpect(jsonPath("$.executionVersion").value(0));
  move(id,auth,moveBody("ANALYSIS",0)).andExpect(status().isOk());
  String update=json.writeValueAsString(Map.of("executionMode","NON_SOFTWARE","ownerLabel","  Operations lead  ","expectedVersion",0,
      "title","Service improvement","problem","The service needs a review","baseline","Current queue","expectedBenefit","Shorter wait"));
  execution(id,auth,update).andExpect(status().isOk()).andExpect(jsonPath("$.id").value(id.toString()))
    .andExpect(jsonPath("$.executionMode").value("NON_SOFTWARE")).andExpect(jsonPath("$.executionVersion").value(1))
    .andExpect(jsonPath("$.ownerLabel").value("Operations lead")).andExpect(jsonPath("$.stageVersion").value(1))
    .andExpect(jsonPath("$.title").value("Service improvement")).andExpect(jsonPath("$.problem").value("The service needs a review"))
    .andExpect(jsonPath("$.baseline").value("Current queue")).andExpect(jsonPath("$.expected_benefit").value("Shorter wait"));
  mvc.perform(get("/api/nextproject/projects").header("Authorization","Bearer "+auth)).andExpect(status().isOk())
    .andExpect(jsonPath("$[0].executionMode").value("NON_SOFTWARE")).andExpect(jsonPath("$[0].ownerLabel").value("Operations lead"))
    .andExpect(jsonPath("$[0].executionVersion").value(1));
  execution(id,auth,update).andExpect(status().isConflict()).andExpect(jsonPath("$.detail").value("project_execution_version_conflict"));
  String reset=json.writeValueAsString(Map.of("executionMode","SOFTWARE","expectedVersion",1));
  execution(id,auth,reset).andExpect(status().isOk()).andExpect(jsonPath("$.title").value("Service improvement"))
    .andExpect(jsonPath("$.executionVersion").value(2)).andExpect(jsonPath("$.ownerLabel").doesNotExist());
  execution(id,auth,json.writeValueAsString(Map.of("executionMode","SOFTWARE","expectedVersion",2)))
    .andExpect(status().isOk()).andExpect(jsonPath("$.executionVersion").value(2));
  assertEquals(1,db.queryForObject("select count(*) from project_stage_changes",Integer.class));
  assertEquals(0,sourceCalls.get());
 }
 @Test void executionSettingsValidateInputsAndRespectCurrentTenantAndRoles()throws Exception {
  var id=stageProject(UUID.fromString(INSTITUTION));var other=stageProject(UUID.randomUUID());
  String body=json.writeValueAsString(Map.of("executionMode","SOFTWARE","expectedVersion",0));
  execution(id,null,body).andExpect(status().isUnauthorized());
  execution(id,token("nextlife-web",INSTITUTION,"nextproject.view"),body).andExpect(status().isForbidden());
  execution(id,token("nextlife-web",INSTITUTION,"nextproject.update"),body).andExpect(status().isForbidden());
  execution(other,operator(),body).andExpect(status().isNotFound());
  for(var invalid:List.of(Map.of("executionMode","FAKE","expectedVersion",0),
    Map.of("executionMode","SOFTWARE","expectedVersion",-1),Map.of("executionMode","SOFTWARE"),
    Map.of("executionMode","SOFTWARE","expectedVersion",0,"ownerLabel","x".repeat(161)),
    Map.of("executionMode","SOFTWARE","expectedVersion",0,"problem","too short"),
    Map.of("executionMode","SOFTWARE","expectedVersion",0,"title","   "))){
   execution(id,operator(),json.writeValueAsString(invalid)).andExpect(status().isBadRequest());
  }
  assertEquals(0L,db.queryForObject("select execution_version from projects where id=?",Long.class,id));
 }
 @Test void createSupportsOptionalExecutionSettingsAndIdempotentRetry()throws Exception {
  var body=new HashMap<String,Object>(draft(UUID.randomUUID()));body.remove("feedbackId");
  String auth=operator(), path="/api/nextproject/projects";
  var legacyKey=UUID.randomUUID();
  mvc.perform(post(path).header("Authorization","Bearer "+auth).header("Idempotency-Key",legacyKey)
      .contentType(MediaType.APPLICATION_JSON).content(json.writeValueAsString(body)))
    .andExpect(status().isCreated()).andExpect(jsonPath("$.executionMode").value("UNDECIDED"));
  body.put("executionMode","UNDECIDED");
  mvc.perform(post(path).header("Authorization","Bearer "+auth).header("Idempotency-Key",legacyKey)
      .contentType(MediaType.APPLICATION_JSON).content(json.writeValueAsString(body))).andExpect(status().isOk());
  body.put("executionMode","SOFTWARE");body.put("ownerLabel"," Platform lead ");
  var key=UUID.randomUUID();
  for(int expectedStatus:List.of(201,200)){
   mvc.perform(post(path).header("Authorization","Bearer "+auth).header("Idempotency-Key",key)
       .contentType(MediaType.APPLICATION_JSON).content(json.writeValueAsString(body))).andExpect(status().is(expectedStatus))
     .andExpect(jsonPath("$.executionMode").value("SOFTWARE")).andExpect(jsonPath("$.ownerLabel").value("Platform lead"))
     .andExpect(jsonPath("$.executionVersion").value(0));
  }
  body.put("executionMode","NON_SOFTWARE");
  mvc.perform(post(path).header("Authorization","Bearer "+auth).header("Idempotency-Key",key)
      .contentType(MediaType.APPLICATION_JSON).content(json.writeValueAsString(body))).andExpect(status().isConflict());
 }
 String supportPath(UUID id){return "/api/nextproject/projects/"+id+"/support-plan";}
 org.springframework.test.web.servlet.ResultActions updateSupport(UUID id,String jwt,Map<String,?> data)throws Exception{
  var request=put(supportPath(id)).contentType(MediaType.APPLICATION_JSON).content(json.writeValueAsString(data));
  if(jwt!=null)request.header("Authorization","Bearer "+jwt);
  return mvc.perform(request);
 }
 @Test void supportPlanIsReadOnlyUntilEditedAndStoresExactBudgetAndFundingNotes()throws Exception {
  var id=stageProject(UUID.fromString(INSTITUTION));
  var auth=operator();
  mvc.perform(get(supportPath(id)).header("Authorization","Bearer "+auth)).andExpect(status().isOk())
    .andExpect(jsonPath("$.projectId").value(id.toString())).andExpect(jsonPath("$.version").value(0))
    .andExpect(jsonPath("$.fundingState").value("NONE")).andExpect(jsonPath("$.plannedBudget").doesNotExist());
  assertEquals(0,db.queryForObject("select count(*) from project_support_plans",Integer.class));
  updateSupport(id,auth,Map.of("expectedVersion",0,"fundingState","NONE")).andExpect(status().isOk())
    .andExpect(jsonPath("$.version").value(0));
  assertEquals(0,db.queryForObject("select count(*) from project_support_plans",Integer.class));
  var plan=new HashMap<String,Object>(Map.of("expectedVersion",0,"fundingState","PREPARING","plannedBudget","999999999999.99",
      "currency","EUR","fundingProgramme"," Synthetic funding ","fundingCallRef","CALL-A","fundingDeadline","2028-02-29"));
  updateSupport(id,auth,plan).andExpect(status().isOk()).andExpect(jsonPath("$.version").value(1))
    .andExpect(jsonPath("$.fundingProgramme").value("Synthetic funding"));
  mvc.perform(get(supportPath(id)).header("Authorization","Bearer "+auth)).andExpect(status().isOk())
    .andExpect(jsonPath("$.version").value(1)).andExpect(jsonPath("$.plannedBudget").value("999999999999.99"))
    .andExpect(jsonPath("$.fundingDeadline").value("2028-02-29")).andExpect(jsonPath("$.fundingCallRef").value("CALL-A"));
  updateSupport(id,auth,plan).andExpect(status().isConflict())
    .andExpect(jsonPath("$.detail").value("project_support_plan_version_conflict"));
  plan.put("expectedVersion",1);
  updateSupport(id,auth,plan).andExpect(status().isOk()).andExpect(jsonPath("$.version").value(1));
  updateSupport(id,auth,Map.of("expectedVersion",1,"fundingState","SUBMITTED_EXTERNALLY")).andExpect(status().isOk())
    .andExpect(jsonPath("$.version").value(2)).andExpect(jsonPath("$.fundingState").value("SUBMITTED_EXTERNALLY"))
    .andExpect(jsonPath("$.plannedBudget").doesNotExist()).andExpect(jsonPath("$.fundingDeadline").doesNotExist());
  assertEquals(0L,db.queryForObject("select stage_version from projects where id=?",Long.class,id));
  assertEquals(0L,db.queryForObject("select execution_version from projects where id=?",Long.class,id));
  assertEquals(0,sourceCalls.get());
 }
 @Test void supportPlanNeedsCorrectRolesTenantAndFieldValues()throws Exception {
  var id=stageProject(UUID.fromString(INSTITUTION));var other=stageProject(UUID.randomUUID());
  var auth=operator();var viewer=token("nextlife-web",INSTITUTION,"nextproject.view");
  var body=Map.of("expectedVersion",0,"fundingState","RESEARCHING");
  mvc.perform(get(supportPath(id))).andExpect(status().isUnauthorized());
  mvc.perform(get(supportPath(id)).header("Authorization","Bearer "+viewer)).andExpect(status().isOk());
  mvc.perform(get(supportPath(other)).header("Authorization","Bearer "+viewer)).andExpect(status().isNotFound());
  updateSupport(id,null,body).andExpect(status().isUnauthorized());
  updateSupport(id,viewer,body).andExpect(status().isForbidden());
  updateSupport(id,token("nextlife-web",INSTITUTION,"nextproject.update"),body).andExpect(status().isForbidden());
  updateSupport(other,auth,body).andExpect(status().isNotFound());
  for(var invalid:List.of(Map.of("plannedBudget",1,"currency","EUR"),Map.of("plannedBudget","0.001","currency","EUR"),
    Map.of("plannedBudget","1e2","currency","EUR"),Map.of("plannedBudget","-1","currency","EUR"),
    Map.of("plannedBudget","10.00"),Map.of("currency","USD"),Map.of("plannedBudget","1","currency","GBP"),
    Map.of("fundingDeadline","2027-02-29"),Map.of("fundingDeadline","0000-01-01"),
    Map.of("fundingCallRef","line\nbreak"),Map.of("fundingProgramme","x".repeat(161)),
    Map.of("fundingState","AWARDED"),Map.of("expectedVersion",-1))){
   var data=new HashMap<String,Object>(body);
   data.putAll(invalid);
   updateSupport(id,auth,data).andExpect(status().isBadRequest());
  }
  assertEquals(0,db.queryForObject("select count(*) from project_support_plans",Integer.class));
 }
 @Test void concurrentFirstSupportPlanWritesWithSameVersionCommitOnce()throws Exception {
  var id=stageProject(UUID.fromString(INSTITUTION));var auth=operator();
  var ready=new java.util.concurrent.CountDownLatch(1);
  try(var pool=java.util.concurrent.Executors.newFixedThreadPool(2)){
   var one=pool.submit(()->{ready.await();return updateSupport(id,auth,Map.of("expectedVersion",0,"fundingState","RESEARCHING")).andReturn().getResponse().getStatus();});
   var two=pool.submit(()->{ready.await();return updateSupport(id,auth,Map.of("expectedVersion",0,"fundingState","PREPARING")).andReturn().getResponse().getStatus();});
   ready.countDown();
   assertEquals(Set.of(200,409),Set.of(one.get(10,java.util.concurrent.TimeUnit.SECONDS),two.get(10,java.util.concurrent.TimeUnit.SECONDS)));
  }
  assertEquals(1,db.queryForObject("select count(*) from project_support_plans",Integer.class));
 }
 @Test void validatesQrTargetAndProjectsOnlyOpaqueFeedbackReferences()throws Exception {
  var body=new HashMap<String,Object>(draft(UUID.randomUUID()));body.remove("feedbackId");
  String id=json.readTree(mvc.perform(post("/api/nextproject/projects").header("Authorization","Bearer "+operator())
   .header("Idempotency-Key",UUID.randomUUID()).contentType(MediaType.APPLICATION_JSON).content(json.writeValueAsString(body)))
   .andExpect(status().isCreated()).andReturn().getResponse().getContentAsString()).get("id").asText();
  String path="/api/nextproject/projects/"+id;
  String viewer=token("nextlife-web",INSTITUTION,"nextproject.view");
  mvc.perform(get(path+"/qr-target").header("Authorization","Bearer "+viewer)).andExpect(status().isForbidden());
  mvc.perform(get(path+"/qr-target").header("Authorization","Bearer "+operator())).andExpect(status().isOk())
    .andExpect(jsonPath("$.id").value(id)).andExpect(jsonPath("$.title").doesNotExist());
  mvc.perform(get(path+"/qr-feedback").header("Authorization","Bearer "+viewer)).andExpect(status().isOk())
    .andExpect(jsonPath("$[0].feedbackId").value("00000000-0000-4000-8000-000000000001"))
    .andExpect(jsonPath("$[0].description").doesNotExist());
  int calls=sourceCalls.get();
  mvc.perform(get("/api/nextproject/projects/"+UUID.randomUUID()+"/qr-feedback").header("Authorization","Bearer "+viewer)).andExpect(status().isNotFound());
  assertEquals(calls,sourceCalls.get());
  sourceStatus.set(503);
  mvc.perform(get(path+"/qr-feedback").header("Authorization","Bearer "+viewer)).andExpect(status().isServiceUnavailable());
  mvc.perform(get(path).header("Authorization","Bearer "+viewer)).andExpect(status().isOk());
 }
}
