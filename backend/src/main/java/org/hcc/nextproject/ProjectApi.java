package org.hcc.nextproject;
import java.util.*;
import java.time.*;
import java.net.*;
import java.net.http.*;
import java.net.http.HttpRequest;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import tools.jackson.databind.ObjectMapper;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.support.TransactionTemplate;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
@RestController @RequestMapping("/api/nextproject")
class ProjectApi {
 record Development(@NotBlank @Pattern(regexp="NEXTDEVELOPER") String path,
                    @NotBlank @Pattern(regexp="Next[A-Za-z0-9]{1,72}") String moduleName){}
 record Draft(@NotBlank @Size(max=160) String title,@NotBlank @Size(min=10,max=5000) String problem,@NotBlank @Size(max=2000) String baseline,@NotBlank @Size(max=2000) String expectedBenefit,UUID feedbackId,@NotBlank @Size(min=10,max=2000) String reason,@Valid Development development){}
 // JSON shape used before optional development metadata; preserves existing idempotent retries.
 record LegacyDraft(String title,String problem,String baseline,String expectedBenefit,UUID feedbackId,String reason){}
 record VerifiedAnalysisSource(UUID feedbackId,long linkedVersion,long currentVersion,String state,String reason){}
 record Link(@NotNull UUID feedbackId,@NotBlank @Size(min=10,max=2000) String reason){}
 private final JdbcTemplate db;private final TransactionTemplate tx;private final Access access;private final ObjectMapper json;private final String source;
 private final HttpClient http=HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(2)).followRedirects(HttpClient.Redirect.NEVER).build();
 ProjectApi(JdbcTemplate db,TransactionTemplate tx,Access access,ObjectMapper json,@Value("${nextvoice-url}") String source){this.db=db;this.tx=tx;this.access=access;this.json=json;this.source=source.replaceAll("/$","");}
 @GetMapping("/capabilities") ResponseEntity<?> capabilities(@AuthenticationPrincipal Jwt jwt){
  access.require(jwt,"view");return ok(Map.of("developmentDraftVersion",1,"supportedDevelopmentPaths",List.of("NEXTDEVELOPER")));
 }
 @GetMapping("/projects") ResponseEntity<?> list(@AuthenticationPrincipal Jwt jwt,@RequestParam(defaultValue="") String query,@RequestParam(defaultValue="0") int page){access.require(jwt,"view");if(query.length()>100||page<0||page>100000)throw error(HttpStatus.BAD_REQUEST);return ok(db.queryForList("select id,title,status,created_at from projects where institution_id=? and lower(title) like ? order by created_at desc,id limit 50 offset ?",access.institution,"%"+query.toLowerCase(Locale.ROOT)+"%",page*50));}
 @GetMapping("/projects/{id}") ResponseEntity<?> detail(@AuthenticationPrincipal Jwt jwt,@PathVariable UUID id){access.require(jwt,"view");return ok(project(id));}
 @GetMapping("/projects/{id}/factory-export") ResponseEntity<?> factoryExport(@AuthenticationPrincipal Jwt jwt,@PathVariable UUID id){
  access.require(jwt,"view");
  // One SQL statement provides a consistent project/link snapshot even during concurrent linking.
  var rows=db.queryForList("select p.id,p.title,p.problem,p.baseline,p.expected_benefit,p.status,p.creation_reason,p.creation_origin,p.development_path,p.module_name,l.feedback_id,l.source_version from projects p left join project_feedback_links l on l.project_id=p.id where p.id=? and p.institution_id=? order by l.feedback_id",id,access.institution);
  if(rows.isEmpty())throw error(HttpStatus.NOT_FOUND);
  var row=rows.getFirst();var source=new TreeMap<String,Object>();
  for(String field:List.of("id","title","problem","baseline","expected_benefit","status","creation_reason","creation_origin"))source.put(field,row.get(field));
  putDevelopment(source,row);
  var refs=rows.stream().filter(r->r.get("feedback_id")!=null).map(r->Map.of("feedback_id",r.get("feedback_id"),"source_version",r.get("source_version"))).toList();
  source.put("feedbackRefs",refs);
  source.put("origin",refs.isEmpty()?"MANUAL":"NEXTVOICE");
  String digest=hash(source);
  return ok(Map.of("schemaVersion",1,"projectId",id,"institutionId",access.institution,
    "sourceVersion","sha256:"+digest,"sourceDigest",digest,"project",source));
 }
 // An analysis card is not authorized by the project alone: recheck the linked source with the reader's token.
 @GetMapping("/projects/{id}/analysis-sources/{feedbackId}") ResponseEntity<?> analysisSource(
     @AuthenticationPrincipal Jwt jwt,@PathVariable UUID id,@PathVariable UUID feedbackId){
  access.require(jwt,"view");
  var rows=db.queryForList("select l.source_version,l.reason from projects p join project_feedback_links l on l.project_id=p.id where p.id=? and p.institution_id=? and l.feedback_id=?",id,access.institution,feedbackId);
  if(rows.isEmpty())throw error(HttpStatus.NOT_FOUND);
  var linked=rows.getFirst();
  long linkedVersion=((Number)linked.get("source_version")).longValue();
  long version;
  try{version=verify(jwt,feedbackId);}
  catch(ResponseStatusException ex){
   if(ex.getStatusCode()==HttpStatus.FORBIDDEN)return ok(Map.of("state","RESTRICTED"));
   if(ex.getStatusCode()==HttpStatus.SERVICE_UNAVAILABLE)return ok(Map.of("state","UNAVAILABLE"));
   throw ex;
  }
  if(version<linkedVersion)return ok(Map.of("state","UNAVAILABLE"));
  return ok(new VerifiedAnalysisSource(feedbackId,linkedVersion,version,
      version==linkedVersion?"VERIFIED":"CHANGED",(String)linked.get("reason")));
 }
 @GetMapping("/feedback/{id}/projects") ResponseEntity<?> linked(@AuthenticationPrincipal Jwt jwt,@PathVariable UUID id){access.require(jwt,"view");verify(jwt,id);return ok(db.queryForList("select p.id,p.title,p.status,l.id as link_id,l.reason,l.source_version from projects p join project_feedback_links l on p.id=l.project_id where p.institution_id=? and l.feedback_id=? order by l.created_at",access.institution,id));}
 @PostMapping("/projects") ResponseEntity<?> create(@AuthenticationPrincipal Jwt jwt,@RequestHeader("Idempotency-Key") UUID key,@Valid @RequestBody Draft draft){access.require(jwt,"create");access.require(jwt,"view");if(draft.problem().strip().length()<10||draft.reason().strip().length()<10)throw error(HttpStatus.BAD_REQUEST);String fingerprint=hash(draft.development()==null
      ?new LegacyDraft(draft.title(),draft.problem(),draft.baseline(),draft.expectedBenefit(),draft.feedbackId(),draft.reason())
      :draft);var prior=db.queryForList("select id,fingerprint from projects where created_by=? and request_key=?",jwt.getSubject(),key);if(!prior.isEmpty())return replay(prior.getFirst(),fingerprint);
  long version=draft.feedbackId()==null?0:verify(jwt,draft.feedbackId());UUID id=UUID.randomUUID();
  try{tx.executeWithoutResult(status->{db.update("insert into projects(id,institution_id,created_by,request_key,fingerprint,title,problem,baseline,expected_benefit,status,created_at,creation_reason,creation_origin,development_path,module_name) values(?,?,?,?,?,?,?,?,?,'DRAFT',?,?,?,?,?)",id,access.institution,jwt.getSubject(),key,fingerprint,draft.title().strip(),draft.problem().strip(),draft.baseline().strip(),draft.expectedBenefit().strip(),java.sql.Timestamp.from(Instant.now()),draft.reason().strip(),draft.feedbackId()==null?"MANUAL":"NEXTVOICE",
      draft.development()==null?null:draft.development().path(),draft.development()==null?null:draft.development().moduleName());if(draft.feedbackId()!=null)insertLink(id,draft.feedbackId(),version,draft.reason().strip(),jwt.getSubject());});}
  catch(DataIntegrityViolationException failure){var duplicate=db.queryForList("select id,fingerprint from projects where created_by=? and request_key=?",jwt.getSubject(),key);if(!duplicate.isEmpty())return replay(duplicate.getFirst(),fingerprint);throw error(HttpStatus.CONFLICT);}
  return ResponseEntity.status(HttpStatus.CREATED).cacheControl(CacheControl.noStore()).body(project(id));
 }
 @PostMapping("/projects/{id}/feedback") ResponseEntity<?> link(@AuthenticationPrincipal Jwt jwt,@PathVariable UUID id,@Valid @RequestBody Link request){access.require(jwt,"update");access.require(jwt,"view");if(request.reason().strip().length()<10)throw error(HttpStatus.BAD_REQUEST);project(id);long version=verify(jwt,request.feedbackId());
  var prior=db.queryForList("select reason from project_feedback_links where project_id=? and feedback_id=?",id,request.feedbackId());if(!prior.isEmpty()){if(!prior.getFirst().get("reason").equals(request.reason().strip()))throw error(HttpStatus.CONFLICT);return ok(project(id));}
  try{insertLink(id,request.feedbackId(),version,request.reason().strip(),jwt.getSubject());}catch(DataIntegrityViolationException duplicate){throw error(HttpStatus.CONFLICT);}return ok(project(id));
 }
 private void insertLink(UUID id,UUID feedback,long version,String reason,String actor){db.update("insert into project_feedback_links(id,project_id,feedback_id,source_version,reason,created_by,created_at) values(?,?,?,?,?,?,?)",UUID.randomUUID(),id,feedback,version,reason,actor,java.sql.Timestamp.from(Instant.now()));}
 private Map<String,Object> project(UUID id){var values=db.queryForList("select id,title,problem,baseline,expected_benefit,status,created_at,creation_reason,creation_origin,development_path,module_name from projects where id=? and institution_id=?",id,access.institution);if(values.isEmpty())throw error(HttpStatus.NOT_FOUND);var value=values.getFirst();putDevelopment(value,value);value.remove("development_path");value.remove("module_name");value.put("feedbackLinks",db.queryForList("select id,feedback_id,source_version,reason from project_feedback_links where project_id=? order by created_at",id));return value;}
 private static void putDevelopment(Map<String,Object> target,Map<String,Object> row){
  if(row.get("development_path")!=null){
   var route=new TreeMap<String,Object>();
   route.put("moduleName",row.get("module_name"));route.put("path",row.get("development_path"));
   target.put("development",route);
  }
 }
 private ResponseEntity<?> replay(Map<String,Object> prior,String fingerprint){if(!fingerprint.equals(prior.get("fingerprint")))throw error(HttpStatus.CONFLICT);return ok(project(UUID.fromString(prior.get("id").toString())));}
 private long verify(Jwt jwt,UUID id){try{var request=HttpRequest.newBuilder(URI.create(source+"/api/nextvoice/integration/feedback/"+id)).timeout(Duration.ofSeconds(4)).header("Authorization","Bearer "+jwt.getTokenValue()).GET().build();var response=http.send(request,HttpResponse.BodyHandlers.ofInputStream());try(var in=response.body()){if(response.statusCode()==401||response.statusCode()==403||response.statusCode()==404)throw error(HttpStatus.FORBIDDEN);if(response.statusCode()!=200)throw error(HttpStatus.SERVICE_UNAVAILABLE);byte[] body=in.readNBytes(16385);if(body.length>16384)throw error(HttpStatus.SERVICE_UNAVAILABLE);var data=json.readTree(body);if(!access.institution.toString().equals(data.path("institutionId").asText())||!id.toString().equals(data.path("feedbackId").asText())||!data.path("version").isIntegralNumber()||!data.path("version").canConvertToLong()||data.path("version").asLong()<0)throw error(HttpStatus.FORBIDDEN);return data.path("version").asLong();}}
 catch(ResponseStatusException e){throw e;}catch(InterruptedException e){Thread.currentThread().interrupt();throw error(HttpStatus.SERVICE_UNAVAILABLE);}catch(Exception e){throw error(HttpStatus.SERVICE_UNAVAILABLE);}}
 private String hash(Object value){try{return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(json.writeValueAsBytes(value)));}catch(Exception e){throw new IllegalStateException(e);}}
 private static ResponseStatusException error(HttpStatus status){return new ResponseStatusException(status,"project_contract_failed");}
 private static ResponseEntity<?> ok(Object value){return ResponseEntity.ok().cacheControl(CacheControl.noStore()).body(value);}
}
