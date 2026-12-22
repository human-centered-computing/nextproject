-- Planning metadata only: no payments, funding applications, or eligibility decisions.
CREATE TABLE project_support_plans (
    project_id uuid PRIMARY KEY REFERENCES projects(id),
    version bigint NOT NULL CHECK (version > 0),
    currency varchar(3) CHECK (currency IN ('TRY','EUR','USD')),
    planned_budget decimal(14,2) CHECK (planned_budget >= 0),
    funding_programme varchar(160),
    funding_call_ref varchar(160),
    funding_deadline date,
    funding_state varchar(24) NOT NULL CHECK (funding_state IN
        ('NONE','RESEARCHING','PREPARING','SUBMITTED_EXTERNALLY','AWARDED_EXTERNALLY','NOT_AWARDED')),
    CHECK ((currency IS NULL AND planned_budget IS NULL) OR (currency IS NOT NULL AND planned_budget IS NOT NULL))
);
