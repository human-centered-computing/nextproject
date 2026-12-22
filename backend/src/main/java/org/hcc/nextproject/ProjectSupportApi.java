package org.hcc.nextproject;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.UUID;
import org.springframework.http.*;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.transaction.support.TransactionTemplate;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import tools.jackson.databind.JsonNode;

@RestController
@RequestMapping("/api/nextproject/projects/{id}/support-plan")
class ProjectSupportApi {
    private static final String FUNDING_STATES =
        "NONE|RESEARCHING|PREPARING|SUBMITTED_EXTERNALLY|AWARDED_EXTERNALLY|NOT_AWARDED";

    record PlanWrite(@NotNull @PositiveOrZero Long expectedVersion,
                     @Pattern(regexp = "TRY|EUR|USD") String currency,
                     JsonNode plannedBudget,
                     @Size(max = 160) String fundingProgramme,
                     @Size(max = 160) String fundingCallRef,
                     @Pattern(regexp = "[0-9]{4}-[0-9]{2}-[0-9]{2}") String fundingDeadline,
                     @NotBlank @Pattern(regexp = FUNDING_STATES) String fundingState) {}

    record Plan(UUID projectId, long version, String currency, String plannedBudget,
                String fundingProgramme, String fundingCallRef, String fundingDeadline, String fundingState) {
        private Plan atVersion(long next) {
            return new Plan(projectId, next, currency, plannedBudget, fundingProgramme, fundingCallRef,
                fundingDeadline, fundingState);
        }
    }

    private final JdbcTemplate db;
    private final TransactionTemplate tx;
    private final Access access;

    ProjectSupportApi(JdbcTemplate db, TransactionTemplate tx, Access access) {
        this.db = db;
        this.tx = tx;
        this.access = access;
    }

    @GetMapping
    ResponseEntity<Plan> get(@AuthenticationPrincipal Jwt jwt, @PathVariable UUID id) {
        access.require(jwt, "view");
        return ok(plan(id));
    }

    @PutMapping
    ResponseEntity<Plan> put(@AuthenticationPrincipal Jwt jwt, @PathVariable UUID id,
                             @Valid @RequestBody PlanWrite request) {
        access.require(jwt, "view");
        access.require(jwt, "update");
        BigDecimal budget = budget(request.plannedBudget());
        if ((budget == null) != (request.currency() == null)) throw invalid("project_budget_requires_currency");
        LocalDate deadline = deadline(request.fundingDeadline());
        String programme = plainText(request.fundingProgramme());
        String callRef = plainText(request.fundingCallRef());
        Plan result = tx.execute(status -> {
            // Serialize first-time inserts and later edits on the tenant's existing project row.
            if (db.queryForList("select id from projects where id=? and institution_id=? for update",
                    id, access.institution).isEmpty()) throw notFound();
            Plan current = plan(id);
            if (current.version() != request.expectedVersion()) throw conflict();
            Plan desired = new Plan(id, current.version(), request.currency(), displayBudget(budget),
                programme, callRef, deadline == null ? null : deadline.toString(), request.fundingState());
            if (current.equals(desired)) return current;
            long next = current.version() + 1;
            if (current.version() == 0) {
                db.update("""
                    insert into project_support_plans(project_id,version,currency,planned_budget,
                    funding_programme,funding_call_ref,funding_deadline,funding_state) values(?,?,?,?,?,?,?,?)
                    """, id, next, request.currency(), budget, programme, callRef, deadline, request.fundingState());
            } else {
                int changed = db.update("""
                    update project_support_plans set version=?,currency=?,planned_budget=?,funding_programme=?,
                    funding_call_ref=?,funding_deadline=?,funding_state=? where project_id=? and version=?
                    """, next, request.currency(), budget, programme, callRef, deadline, request.fundingState(), id,
                    current.version());
                if (changed != 1) throw conflict();
            }
            return desired.atVersion(next);
        });
        return ok(result);
    }

    private Plan plan(UUID id) {
        return db.query("""
            select coalesce(s.version,0) as version,s.currency,s.planned_budget,s.funding_programme,
            s.funding_call_ref,s.funding_deadline,coalesce(s.funding_state,'NONE') as funding_state
            from projects p left join project_support_plans s on s.project_id=p.id
            where p.id=? and p.institution_id=?
            """, (rs, n) -> {
                LocalDate deadline = rs.getObject("funding_deadline", LocalDate.class);
                return new Plan(id, rs.getLong("version"), rs.getString("currency"),
                    displayBudget(rs.getBigDecimal("planned_budget")), rs.getString("funding_programme"),
                    rs.getString("funding_call_ref"), deadline == null ? null : deadline.toString(),
                    rs.getString("funding_state"));
            }, id, access.institution).stream().findFirst().orElseThrow(ProjectSupportApi::notFound);
    }

    private static BigDecimal budget(JsonNode value) {
        if (value == null || value.isNull()) return null;
        if (!value.isString() || !value.asString().matches("[0-9]{1,12}(\\.[0-9]{1,2})?"))
            throw invalid("project_budget_invalid_decimal");
        return new BigDecimal(value.asString());
    }

    private static String displayBudget(BigDecimal value) {
        return value == null ? null : value.stripTrailingZeros().toPlainString();
    }

    private static LocalDate deadline(String value) {
        if (value == null) return null;
        try {
            LocalDate date = LocalDate.parse(value);
            if (date.getYear() < 1) throw invalid("project_funding_deadline_invalid");
            return date;
        } catch (DateTimeParseException e) {
            throw invalid("project_funding_deadline_invalid");
        }
    }

    private static String plainText(String value) {
        if (value == null) return null;
        if (value.codePoints().anyMatch(Character::isISOControl)) throw invalid("project_funding_text_invalid");
        return value.isBlank() ? null : value.strip();
    }

    private static ResponseStatusException invalid(String code) {
        return new ResponseStatusException(HttpStatus.BAD_REQUEST, code);
    }
    private static ResponseStatusException notFound() {
        return new ResponseStatusException(HttpStatus.NOT_FOUND, "project_contract_failed");
    }
    private static ResponseStatusException conflict() {
        return new ResponseStatusException(HttpStatus.CONFLICT, "project_support_plan_version_conflict");
    }
    private static ResponseEntity<Plan> ok(Plan plan) {
        return ResponseEntity.ok().cacheControl(CacheControl.noStore()).body(plan);
    }
}
