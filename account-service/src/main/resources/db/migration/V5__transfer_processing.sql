CREATE TABLE IF NOT EXISTS account.transfer_processing (
    transfer_id   UUID PRIMARY KEY,
    processed_at  TIMESTAMPTZ NOT NULL DEFAULT NOW()
);
