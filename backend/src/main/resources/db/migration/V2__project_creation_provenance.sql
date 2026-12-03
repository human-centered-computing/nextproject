ALTER TABLE projects ADD COLUMN creation_reason varchar(2000);
ALTER TABLE projects ADD COLUMN creation_origin varchar(24) CHECK (creation_origin IN ('MANUAL','NEXTVOICE'));
-- Existing projects are left NULL; historical reasons/origins must not be invented.
