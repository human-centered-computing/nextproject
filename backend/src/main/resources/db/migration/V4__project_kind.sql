ALTER TABLE projects ADD COLUMN project_kind VARCHAR(16);
ALTER TABLE projects ADD CONSTRAINT recognized_project_kind
  CHECK (project_kind IS NULL OR project_kind IN ('SOFTWARE', 'SOCIAL', 'WRITING'));
ALTER TABLE projects ADD CONSTRAINT software_only_development_path
  CHECK (development_path IS NULL OR project_kind IS NULL OR project_kind = 'SOFTWARE');
