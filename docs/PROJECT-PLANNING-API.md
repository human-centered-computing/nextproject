# Project execution, budget, and funding planning API

All paths are rooted at `/api/nextproject` and requests stay in the institution of the authenticated project operator. These settings do not perform or authorize work, submit funding applications, verify external outcomes, or make payments. They do not alter lifecycle stages, QR references, or evidence.

## Execution and planning

Project create supports optional `executionMode` (`UNDECIDED`, `SOFTWARE`, or `NON_SOFTWARE`) and `ownerLabel` (plain label up to 160 characters, not an account assignment). Defaults are `UNDECIDED` and null. Project detail and lists report those values with `executionVersion`, initially zero.

`PUT /projects/{id}/execution` requires view and update permissions plus the current `executionVersion` as `expectedVersion`. Supply `executionMode`; an omitted, null, or blank `ownerLabel` clears it. Optional `title`, `problem`, `baseline`, or `expectedBenefit` replace those fields only when nonnull and must meet project text validation. The response is the full project record (existing `expected_benefit` response name retained). Unchanged values do not advance the version; stale writes return 409 and `project_execution_version_conflict`.

## Budget and funding plan

`GET /projects/{id}/support-plan` requires view permission and returns `projectId`, `version`, `currency`, `plannedBudget`, `fundingProgramme`, `fundingCallRef`, `fundingDeadline`, and `fundingState`. A project with no plan returns version zero, `NONE`, and null optional values; reading does not create a row.

`PUT /projects/{id}/support-plan` requires view and update permissions. Send the current plan version as `expectedVersion`, plus `fundingState` and any optional fields. This is a replacement; omitted optional fields clear previous values.

- Budget and currency must be supplied together or both omitted/null. Currency is `TRY`, `EUR`, or `USD`. Budget uses a nonnegative decimal JSON string with at most 12 integer and 2 fractional digits. Insignificant zeros are not preserved.
- Funding programme and call reference are plain text (up to 160 characters each); the date is a real calendar date formatted `YYYY-MM-DD`.
- Funding state is `NONE`, `RESEARCHING`, `PREPARING`, `SUBMITTED_EXTERNALLY`, `AWARDED_EXTERNALLY`, or `NOT_AWARDED`. It reflects the operator's record, not external verification.
- An unchanged plan retains its version. A stale write returns 409 and `project_support_plan_version_conflict`.
