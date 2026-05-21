CREATE TABLE IF NOT EXISTS ledger_entries (
    id              UUID PRIMARY KEY,
    transfer_id     UUID NOT NULL,
    from_account_id BIGINT NOT NULL,
    to_account_id   BIGINT NOT NULL,
    amount          NUMERIC(19, 2) NOT NULL,
    currency        VARCHAR(3) NOT NULL,
    entry_type      VARCHAR(32) NOT NULL DEFAULT 'TRANSFER',
    created_at      TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE UNIQUE INDEX IF NOT EXISTS idx_ledger_transfer_id ON ledger_entries (transfer_id);
