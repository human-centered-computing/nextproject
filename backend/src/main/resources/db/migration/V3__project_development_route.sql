ALTER TABLE projects ADD COLUMN development_path VARCHAR(24);
ALTER TABLE projects ADD COLUMN module_name VARCHAR(76);
ALTER TABLE projects ADD CONSTRAINT paired_project_development_route CHECK (
  (development_path IS NULL AND module_name IS NULL)
  OR (development_path IS NOT NULL AND development_path = 'NEXTDEVELOPER' AND module_name IS NOT NULL)
);
