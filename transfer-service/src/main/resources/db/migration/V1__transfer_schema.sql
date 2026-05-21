CREATE TABLE IF NOT EXISTS transfers (
    id                UUID PRIMARY KEY,
    client_request_id VARCHAR(64) NOT NULL UNIQUE,
    from_account_id   BIGINT NOT NULL,
    to_account_id     BIGINT NOT NULL,
    amount            NUMERIC(19, 2) NOT NULL,
    currency          VARCHAR(3) NOT NULL,
    status            VARCHAR(32) NOT NULL,
    user_id           BIGINT NOT NULL,
    failure_reason    VARCHAR(255),
    created_at        TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    completed_at      TIMESTAMPTZ
);

CREATE INDEX IF NOT EXISTS idx_transfers_user_id ON transfers (user_id);
