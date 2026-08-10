package com.torbenjepsen.paymentinstructionservice.paymentinstruction;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Currency;
import java.util.UUID;

public record PaymentInstruction(
        UUID id,
        BigDecimal amount,
        Currency currency,
        String recipientAccountId,
        PaymentInstructionStatus status,
        Instant createdAt) {

    public PaymentInstruction {
        if (amount.signum() <= 0) {
            throw new IllegalArgumentException(
                    "amount must be greater than zero");
        }
    }
}
