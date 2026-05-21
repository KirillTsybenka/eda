package com.bank.messaging;

public final class TransferQueues {

    public static final String ACCOUNT_TRANSFER_REQUESTED = "account.transfer-requested";
    public static final String LEDGER_ACCOUNTS_UPDATED = "ledger.accounts-updated";
    public static final String TRANSFER_LEDGER_RECORDED = "transfer.ledger-recorded";
    public static final String TRANSFER_FAILED = "transfer.failed";
    public static final String NOTIFICATION_LEDGER_RECORDED = "notification.ledger-recorded";
    public static final String NOTIFICATION_FAILED = "notification.failed";

    private TransferQueues() {
    }
}
