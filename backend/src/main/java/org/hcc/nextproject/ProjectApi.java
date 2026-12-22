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
 record Draft(@NotBlank @Size(max=160) String title,@NotBlank @Size(min=10,max=5000) String problem,@NotBlank @Size(max=2000) String baseline,@NotBlank @Size(max=2000) String expectedBenefit,UUID feedbackId,@NotBlank @Size(min=10,max=2000) String reason, @Pattern(regexp=EXECUTION_MODES) String executionMode, @Size(max=160) String ownerLabel){}
 record LegacyDraft(String title,String problem,String baseline,String expectedBenefit,UUID feedbackId,String reason){}
 record Link(@NotNull UUID feedbackId,@NotBlank @Size(min=10,max=2000) String reason){}
 enum Stage { REQUEST, ANALYSIS, DESIGN, DEVELOPMENT, TEST, HUMAN_REVIEW, RELEASE }
 record StageRequest(@NotBlank @Pattern(regexp="REQUEST|ANALYSIS|DESIGN|DEVELOPMENT|TEST|HUMAN_REVIEW|RELEASE") String stage,
                     @NotNull @PositiveOrZero Long expectedVersion){}
 private static final String EXECUTION_MODES="UNDECIDED|SOFTWARE|NON_SOFTWARE";
 private static final String EXECUTION_FIELDS=", execution_mode as \"executionMode\", owner_label as \"ownerLabel\", execution_version as \"executionVersion\"";
 record ExecutionRequest(@NotBlank @Pattern(regexp=EXECUTION_MODES) String executionMode,
                         @Size(max=160) String ownerLabel, @NotNull @PositiveOrZero Long expectedVersion,
                         @Size(max=160) String title, @Size(max=5000) String problem,
                         @Size(max=2000) String baseline, @Size(max=2000) String expectedBenefit){}
 record StageState(UUID projectId,Stage stage,long stageVersion){}
 private final JdbcTemplate db;private final TransactionTemplate tx;private final Access access;private final ObjectMapper json;private final String source;
 private final HttpClient http=HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(2)).followRedirects(HttpClient.Redirect.NEVER).build();
 ProjectApi(JdbcTemplate db,TransactionTemplate tx,Access access,ObjectMapper json,@Value("${nextvoice-url}") String source){this.db=db;this.tx=tx;this.access=access;this.json=json;this.source=source.replaceAll("/$","");}
 @GetMapping("/projects") ResponseEntity<?> list(@AuthenticationPrincipal Jwt jwt,@RequestParam(defaultValue="") String query,@RequestParam(defaultValue="0") int page){access.require(jwt,"view");if(query.length()>100||page<0||page>100000)throw error(HttpStatus.BAD_REQUEST);return ok(db.queryForList("select id,title,status,created_at,stage,stage_version as \"stageVersion\""+EXECUTION_FIELDS+" from projects where institution_id=? and lower(title) like ? order by created_at desc,id limit 50 offset ?",access.institution,"%"+query.toLowerCase(Locale.ROOT)+"%",page*50));}
 @GetMapping("/projects/{id}") ResponseEntity<?> detail(@AuthenticationPrincipal Jwt jwt,@PathVariable UUID id){access.require(jwt,"view");return ok(project(id));}
 @GetMapping("/projects/{id}/qr-target") ResponseEntity<?> qrTarget(@AuthenticationPrincipal Jwt jwt,@PathVariable UUID id){
  access.require(jwt,"view");access.require(jwt,"update");requireProject(id);return ok(Map.of("id",id));
 }
 @GetMapping("/projects/{id}/qr-feedback") ResponseEntity<?> qrFeedback(@AuthenticationPrincipal Jwt jwt,@PathVariable UUID id,
    @RequestParam(defaultValue="0") int page){
  access.require(jwt,"view");requireProject(id);
  if(page<0||page>100000)throw error(HttpStatus.BAD_REQUEST);
  try{
    var req=HttpRequest.newBuilder(URI.create(source+"/api/nextvoice/integration/projects/"+id+"/qr-feedback?page="+page))
        .timeout(Duration.ofSeconds(4)).header("Authorization","Bearer "+jwt.getTokenValue()).GET().build();
    var res=http.send(req,HttpResponse.BodyHandlers.ofInputStream());
    try(var in=res.body()){
      if(res.statusCode()==403)throw error(HttpStatus.FORBIDDEN);
      if(res.statusCode()!=200)throw error(HttpStatus.SERVICE_UNAVAILABLE);
      byte[] bytes=in.readNBytes(16_385);if(bytes.length>16_384)throw error(HttpStatus.SERVICE_UNAVAILABLE);
      var rows=json.readTree(bytes);if(!rows.isArray()||rows.size()>50)throw error(HttpStatus.SERVICE_UNAVAILABLE);
      var safe=new ArrayList<Map<String,Object>>();
      for(var row:rows)safe.add(Map.of("feedbackId",UUID.fromString(row.path("feedbackId").asText()),"sourceVersion",
          row.path("sourceVersion").longValue(),"createdAt",Instant.parse(row.path("createdAt").asText())));
      return ok(safe);
    }
  }catch(ResponseStatusException e){throw e;}catch(InterruptedException e){Thread.currentThread().interrupt();throw error(HttpStatus.SERVICE_UNAVAILABLE);}
   catch(Exception e){throw error(HttpStatus.SERVICE_UNAVAILABLE);}
 }
 private void requireProject(UUID id){
    if(db.queryForList("select id from projects where id=? and institution_id=?",id,access.institution).isEmpty())throw error(HttpStatus.NOT_FOUND);
 }
 @PutMapping("/projects/{id}/stage")
 ResponseEntity<?> updateStage(@AuthenticationPrincipal Jwt jwt,@PathVariable UUID id,@Valid @RequestBody StageRequest request){
  access.require(jwt,"update");
  access.require(jwt,"view");
  Stage requested=Stage.valueOf(request.stage());
  StageState state=tx.execute(transaction->{
   var rows=db.queryForList("select stage,stage_version from projects where id=? and institution_id=? for update",id,access.institution);
   if(rows.isEmpty())throw error(HttpStatus.NOT_FOUND);
   var row=rows.getFirst();
   Stage previous=Stage.valueOf(row.get("stage").toString());
   long version=((Number)row.get("stage_version")).longValue();
   if(version!=request.expectedVersion())throw new ResponseStatusException(HttpStatus.CONFLICT,"project_stage_version_conflict");
   if(previous==requested)return new StageState(id,previous,version);
   long nextVersion=version+1;
   int updated=db.update("update projects set stage=?,stage_version=? where id=? and institution_id=? and stage_version=?",
       requested.name(),nextVersion,id,access.institution,version);
   if(updated!=1)throw new ResponseStatusException(HttpStatus.CONFLICT,"project_stage_version_conflict");
   db.update("insert into project_stage_changes(project_id,institution_id,version,previous_stage,new_stage,actor_subject,changed_at) values(?,?,?,?,?,?,?)",
       id,access.institution,nextVersion,previous.name(),requested.name(),jwt.getSubject(),java.sql.Timestamp.from(Instant.now()));
   return new StageState(id,requested,nextVersion);
  });
  return ok(state);
 }
 @PutMapping("/projects/{id}/execution")
 ResponseEntity<?> updateExecution(@AuthenticationPrincipal Jwt jwt,@PathVariable UUID id,@Valid @RequestBody ExecutionRequest request){
  access.require(jwt,"update");
  access.require(jwt,"view");
  String label=ownerLabel(request.ownerLabel());
  return ok(tx.execute(transaction->{
   var rows=db.queryForList("select execution_mode,owner_label,execution_version,title,problem,baseline,expected_benefit from projects where id=? and institution_id=? for update",id,access.institution);
   if(rows.isEmpty())throw error(HttpStatus.NOT_FOUND);
   var current=rows.getFirst();
   long version=((Number)current.get("execution_version")).longValue();
   if(version!=request.expectedVersion())throw executionConflict();
   String title=planningValue(request.title(),current.get("title"),1);
   String problem=planningValue(request.problem(),current.get("problem"),10);
   String baseline=planningValue(request.baseline(),current.get("baseline"),1);
   String benefit=planningValue(request.expectedBenefit(),current.get("expected_benefit"),1);
   if(!request.executionMode().equals(current.get("execution_mode"))||!Objects.equals(label,current.get("owner_label"))
       ||!Objects.equals(title,current.get("title"))||!Objects.equals(problem,current.get("problem"))
       ||!Objects.equals(baseline,current.get("baseline"))||!Objects.equals(benefit,current.get("expected_benefit"))){
    int changed=db.update("update projects set execution_mode=?,owner_label=?,title=?,problem=?,baseline=?,expected_benefit=?,execution_version=execution_version+1 where id=? and institution_id=? and execution_version=?",
        request.executionMode(),label,title,problem,baseline,benefit,id,access.institution,version);
    if(changed!=1)throw executionConflict();
   }
   return project(id);
  }));
 }
 private static ResponseStatusException executionConflict(){return new ResponseStatusException(HttpStatus.CONFLICT,"project_execution_version_conflict");}
 private static String planningValue(String proposed,Object previous,int minimum){
  if(proposed==null)return (String)previous;
  String value=proposed.strip();
  if(value.length()<minimum)throw error(HttpStatus.BAD_REQUEST);
  return value;
 }
 private static String ownerLabel(String value){return value==null||value.isBlank()?null:value.strip();}
 @GetMapping("/projects/{id}/factory-export") ResponseEntity<?> factoryExport(@AuthenticationPrincipal Jwt jwt,@PathVariable UUID id){
  access.require(jwt,"view");
  // One SQL statement provides a consistent project/link snapshot even during concurrent linking.
  var rows=db.queryForList("select p.id,p.title,p.problem,p.baseline,p.expected_benefit,p.status,p.creation_reason,p.creation_origin,l.feedback_id,l.source_version from projects p left join project_feedback_links l on l.project_id=p.id where p.id=? and p.institution_id=? order by l.feedback_id",id,access.institution);
  if(rows.isEmpty())throw error(HttpStatus.NOT_FOUND);
  var row=rows.getFirst();var source=new TreeMap<String,Object>();
  for(String field:List.of("id","title","problem","baseline","expected_benefit","status","creation_reason","creation_origin"))source.put(field,row.get(field));
  var refs=rows.stream().filter(r->r.get("feedback_id")!=null).map(r->Map.of("feedback_id",r.get("feedback_id"),"source_version",r.get("source_version"))).toList();
  source.put("feedbackRefs",refs);
  source.put("origin",refs.isEmpty()?"MANUAL":"NEXTVOICE");
  String digest=hash(source);
  return ok(Map.of("schemaVersion",1,"projectId",id,"institutionId",access.institution,
    "sourceVersion","sha256:"+digest,"sourceDigest",digest,"project",source));
 }
 @GetMapping("/feedback/{id}/projects") ResponseEntity<?> linked(@AuthenticationPrincipal Jwt jwt,@PathVariable UUID id){access.require(jwt,"view");verify(jwt,id);return ok(db.queryForList("select p.id,p.title,p.status,p.stage,p.stage_version as \"stageVersion\",p.execution_mode as \"executionMode\",p.owner_label as \"ownerLabel\",p.execution_version as \"executionVersion\",l.id as link_id,l.reason,l.source_version from projects p join project_feedback_links l on p.id=l.project_id where p.institution_id=? and l.feedback_id=? order by l.created_at",access.institution,id));}
 @PostMapping("/projects") ResponseEntity<?> create(@AuthenticationPrincipal Jwt jwt,@RequestHeader("Idempotency-Key") UUID key,@Valid @RequestBody Draft draft){access.require(jwt,"create");access.require(jwt,"view");if(draft.problem().strip().length()<10||draft.reason().strip().length()<10)throw error(HttpStatus.BAD_REQUEST);String mode=Objects.requireNonNullElse(draft.executionMode(),"UNDECIDED");String label=ownerLabel(draft.ownerLabel());
  // Preserve idempotent replay of requests recorded before execution settings existed.
  String fingerprint=mode.equals("UNDECIDED")&&label==null
      ?hash(new LegacyDraft(draft.title(),draft.problem(),draft.baseline(),draft.expectedBenefit(),draft.feedbackId(),draft.reason()))
      :hash(new Draft(draft.title(),draft.problem(),draft.baseline(),draft.expectedBenefit(),draft.feedbackId(),draft.reason(),mode,label));var prior=db.queryForList("select id,fingerprint from projects where created_by=? and request_key=?",jwt.getSubject(),key);if(!prior.isEmpty())return replay(prior.getFirst(),fingerprint);
  long version=draft.feedbackId()==null?0:verify(jwt,draft.feedbackId());UUID id=UUID.randomUUID();
  try{tx.executeWithoutResult(status->{db.update("insert into projects(id,institution_id,created_by,request_key,fingerprint,title,problem,baseline,expected_benefit,status,created_at,creation_reason,creation_origin,execution_mode,owner_label) values(?,?,?,?,?,?,?,?,?,'DRAFT',?,?,?,?,?)",id,access.institution,jwt.getSubject(),key,fingerprint,draft.title().strip(),draft.problem().strip(),draft.baseline().strip(),draft.expectedBenefit().strip(),java.sql.Timestamp.from(Instant.now()),draft.reason().strip(),draft.feedbackId()==null?"MANUAL":"NEXTVOICE",mode,label);if(draft.feedbackId()!=null)insertLink(id,draft.feedbackId(),version,draft.reason().strip(),jwt.getSubject());});}
  catch(DataIntegrityViolationException failure){var duplicate=db.queryForList("select id,fingerprint from projects where created_by=? and request_key=?",jwt.getSubject(),key);if(!duplicate.isEmpty())return replay(duplicate.getFirst(),fingerprint);throw error(HttpStatus.CONFLICT);}
  return ResponseEntity.status(HttpStatus.CREATED).cacheControl(CacheControl.noStore()).body(project(id));
 }
 @PostMapping("/projects/{id}/feedback") ResponseEntity<?> link(@AuthenticationPrincipal Jwt jwt,@PathVariable UUID id,@Valid @RequestBody Link request){access.require(jwt,"update");access.require(jwt,"view");if(request.reason().strip().length()<10)throw error(HttpStatus.BAD_REQUEST);project(id);long version=verify(jwt,request.feedbackId());
  var prior=db.queryForList("select reason from project_feedback_links where project_id=? and feedback_id=?",id,request.feedbackId());if(!prior.isEmpty()){if(!prior.getFirst().get("reason").equals(request.reason().strip()))throw error(HttpStatus.CONFLICT);return ok(project(id));}
  try{insertLink(id,request.feedbackId(),version,request.reason().strip(),jwt.getSubject());}catch(DataIntegrityViolationException duplicate){throw error(HttpStatus.CONFLICT);}return ok(project(id));
 }
 @PutMapping("/projects/{id}/feedback/{feedback}/evidence") ResponseEntity<?> recordFeedbackEvidence(
      @AuthenticationPrincipal Jwt jwt,@PathVariable UUID id,@PathVariable UUID feedback){
  access.require(jwt,"update");access.require(jwt,"view");
  if(db.queryForList("select l.id from project_feedback_links l join projects p on p.id=l.project_id where p.institution_id=? and l.project_id=? and l.feedback_id=?",
       access.institution,id,feedback).isEmpty())throw error(HttpStatus.NOT_FOUND);
  long version=verify(jwt,feedback);
  if(version<0)throw error(HttpStatus.SERVICE_UNAVAILABLE);
  String lookup="select id,source_version as \"sourceVersion\",created_at as \"createdAt\" from project_nextvoice_evidence where project_id=? and feedback_id=? and source_version=?";
  var prior=db.queryForList(lookup,id,feedback,version);
  if(!prior.isEmpty())return ok(prior.getFirst());
  try {db.update("insert into project_nextvoice_evidence(id,project_id,feedback_id,source_version,created_by,created_at) values(?,?,?,?,?,?)",
          UUID.randomUUID(),id,feedback,version,jwt.getSubject(),java.sql.Timestamp.from(Instant.now()));}
  catch(DataIntegrityViolationException duplicate){if(db.queryForList(lookup,id,feedback,version).isEmpty())throw error(HttpStatus.CONFLICT);}
  return ok(db.queryForMap(lookup,id,feedback,version));
 }
 private void insertLink(UUID id,UUID feedback,long version,String reason,String actor){db.update("insert into project_feedback_links(id,project_id,feedback_id,source_version,reason,created_by,created_at) values(?,?,?,?,?,?,?)",UUID.randomUUID(),id,feedback,version,reason,actor,java.sql.Timestamp.from(Instant.now()));}
 private Map<String,Object> project(UUID id){var values=db.queryForList("select id,title,problem,baseline,expected_benefit,status,created_at,creation_reason,creation_origin,stage,stage_version as \"stageVersion\""+EXECUTION_FIELDS+" from projects where id=? and institution_id=?",id,access.institution);if(values.isEmpty())throw error(HttpStatus.NOT_FOUND);var value=values.getFirst();value.put("feedbackLinks",db.queryForList("select id,feedback_id,source_version,reason from project_feedback_links where project_id=? order by created_at",id));value.put("nextVoiceEvidence",db.queryForList("select id,source_version as \"sourceVersion\",created_at as \"createdAt\" from project_nextvoice_evidence where project_id=? order by created_at desc,id",id));return value;}
 private ResponseEntity<?> replay(Map<String,Object> prior,String fingerprint){if(!fingerprint.equals(prior.get("fingerprint")))throw error(HttpStatus.CONFLICT);return ok(project(UUID.fromString(prior.get("id").toString())));}
 private long verify(Jwt jwt,UUID id){try{var request=HttpRequest.newBuilder(URI.create(source+"/api/nextvoice/integration/feedback/"+id)).timeout(Duration.ofSeconds(4)).header("Authorization","Bearer "+jwt.getTokenValue()).GET().build();var response=http.send(request,HttpResponse.BodyHandlers.ofInputStream());try(var in=response.body()){if(response.statusCode()==403||response.statusCode()==404)throw error(HttpStatus.FORBIDDEN);if(response.statusCode()!=200)throw error(HttpStatus.SERVICE_UNAVAILABLE);byte[] body=in.readNBytes(16385);if(body.length>16384)throw error(HttpStatus.SERVICE_UNAVAILABLE);var data=json.readTree(body);if(!access.institution.toString().equals(data.path("institutionId").asText())||!id.toString().equals(data.path("feedbackId").asText())||!data.path("version").canConvertToLong())throw error(HttpStatus.FORBIDDEN);return data.path("version").asLong();}}
 catch(ResponseStatusException e){throw e;}catch(InterruptedException e){Thread.currentThread().interrupt();throw error(HttpStatus.SERVICE_UNAVAILABLE);}catch(Exception e){throw error(HttpStatus.SERVICE_UNAVAILABLE);}}
 private String hash(Object value){try{return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(json.writeValueAsBytes(value)));}catch(Exception e){throw new IllegalStateException(e);}}
 private static ResponseStatusException error(HttpStatus status){return new ResponseStatusException(status,"project_contract_failed");}
 private static ResponseEntity<?> ok(Object value){return ResponseEntity.ok().cacheControl(CacheControl.noStore()).body(value);}
}
