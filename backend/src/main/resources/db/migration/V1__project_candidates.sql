CREATE TABLE projects (
 id uuid PRIMARY KEY, institution_id uuid NOT NULL, created_by varchar(200) NOT NULL,
 request_key uuid NOT NULL, fingerprint varchar(64) NOT NULL,
 title varchar(160) NOT NULL, problem varchar(5000) NOT NULL,
 baseline varchar(2000) NOT NULL, expected_benefit varchar(2000) NOT NULL,
 status varchar(24) NOT NULL DEFAULT 'DRAFT' CHECK(status='DRAFT'),
 created_at timestamp with time zone NOT NULL, UNIQUE(created_by,request_key)
);
CREATE TABLE project_feedback_links (
 id uuid PRIMARY KEY, project_id uuid NOT NULL REFERENCES projects(id), feedback_id uuid NOT NULL,
 source_version bigint NOT NULL, reason varchar(2000) NOT NULL, created_by varchar(200) NOT NULL,
 created_at timestamp with time zone NOT NULL, UNIQUE(project_id,feedback_id)
);
CREATE INDEX project_feedback_source ON project_feedback_links(feedback_id);
