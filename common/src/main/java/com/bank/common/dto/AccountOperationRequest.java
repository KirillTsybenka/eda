package com.bank.common.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record AccountOperationRequest(BigDecimal amount, UUID transferId) {
}
