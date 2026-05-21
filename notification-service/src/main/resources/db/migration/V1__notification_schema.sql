CREATE TABLE IF NOT EXISTS notifications (
    id          UUID PRIMARY KEY,
    user_id     BIGINT NOT NULL,
    transfer_id UUID NOT NULL,
    channel     VARCHAR(32) NOT NULL DEFAULT 'LOG',
    message     TEXT NOT NULL,
    status      VARCHAR(32) NOT NULL DEFAULT 'SENT',
    created_at  TIMESTAMPTZ NOT NULL DEFAULT NOW()
);
