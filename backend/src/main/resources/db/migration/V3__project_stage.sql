ALTER TABLE projects ADD COLUMN stage varchar(24) NOT NULL DEFAULT 'REQUEST'
    CHECK (stage IN ('REQUEST','ANALYSIS','DESIGN','DEVELOPMENT','TEST','HUMAN_REVIEW','RELEASE'));
ALTER TABLE projects ADD COLUMN stage_version bigint NOT NULL DEFAULT 0
    CHECK (stage_version >= 0);

-- The version and audit record commit with the stage update, not with work execution.
CREATE TABLE project_stage_changes (
    project_id uuid NOT NULL REFERENCES projects(id),
    institution_id uuid NOT NULL,
    version bigint NOT NULL CHECK (version > 0),
    previous_stage varchar(24) NOT NULL CHECK (previous_stage IN ('REQUEST','ANALYSIS','DESIGN','DEVELOPMENT','TEST','HUMAN_REVIEW','RELEASE')),
    new_stage varchar(24) NOT NULL CHECK (new_stage IN ('REQUEST','ANALYSIS','DESIGN','DEVELOPMENT','TEST','HUMAN_REVIEW','RELEASE')),
    actor_subject varchar(200) NOT NULL,
    changed_at timestamp with time zone NOT NULL,
    PRIMARY KEY (project_id, version),
    CHECK (previous_stage <> new_stage)
);
