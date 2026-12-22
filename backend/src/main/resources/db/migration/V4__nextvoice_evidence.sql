CREATE TABLE project_nextvoice_evidence (
 id uuid PRIMARY KEY,
 project_id uuid NOT NULL,
 feedback_id uuid NOT NULL,
 source_version bigint NOT NULL CHECK (source_version >= 0),
 created_by varchar(200) NOT NULL,
 created_at timestamp with time zone NOT NULL,
 FOREIGN KEY (project_id,feedback_id) REFERENCES project_feedback_links(project_id,feedback_id),
 UNIQUE (project_id,feedback_id,source_version)
);
