CREATE TABLE revoked_tokens
(
    token_id   UUID                     NOT NULL,
    expires_at TIMESTAMP WITH TIME ZONE NOT NULL,

    CONSTRAINT pk_revoked_tokens PRIMARY KEY (token_id)
);

CREATE INDEX idx_revoked_tokens_expires_at
    ON revoked_tokens (expires_at);