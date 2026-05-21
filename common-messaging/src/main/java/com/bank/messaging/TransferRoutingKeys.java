package com.bank.messaging;

public final class TransferRoutingKeys {

    public static final String REQUESTED = "transfer.requested";
    public static final String ACCOUNTS_UPDATED = "transfer.accounts-updated";
    public static final String LEDGER_RECORDED = "transfer.ledger-recorded";
    public static final String FAILED = "transfer.failed";

    private TransferRoutingKeys() {
    }
}
