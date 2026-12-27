ALTER TABLE users
    ADD COLUMN status VARCHAR(20);

UPDATE users
SET status = CASE
    WHEN enabled = TRUE THEN 'ACTIVE'
    ELSE 'INACTIVE'
END;

ALTER TABLE users
    ALTER COLUMN status SET NOT NULL;

ALTER TABLE users
    ALTER COLUMN status SET DEFAULT 'ACTIVE';

ALTER TABLE users
    ADD CONSTRAINT chk_users_status
        CHECK (status IN ('ACTIVE', 'INACTIVE', 'BLOCKED'));

ALTER TABLE users
    DROP COLUMN enabled;