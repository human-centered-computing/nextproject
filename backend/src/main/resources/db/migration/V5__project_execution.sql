-- Project execution metadata is independent of its audited lifecycle stage.
ALTER TABLE projects ADD COLUMN execution_mode varchar(20) NOT NULL DEFAULT 'UNDECIDED'
    CHECK (execution_mode IN ('UNDECIDED','SOFTWARE','NON_SOFTWARE'));
ALTER TABLE projects ADD COLUMN owner_label varchar(160);
ALTER TABLE projects ADD COLUMN execution_version bigint NOT NULL DEFAULT 0
    CHECK (execution_version >= 0);
