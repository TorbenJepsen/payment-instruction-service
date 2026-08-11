package com.torbenjepsen.paymentinstructionservice.paymentinstruction;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Currency;
import java.util.UUID;

import org.junit.jupiter.api.Test;

class PaymentInstructionTest {
    @Test
    void storesProvidedValues() {
        UUID id = UUID.fromString("aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa");
        BigDecimal amount = new BigDecimal("125.50");
        Currency currency = Currency.getInstance("USD");
        String recipientAccountId = "recipient-123";
        PaymentInstructionStatus status = PaymentInstructionStatus.PENDING;
        Instant createdAt = Instant.parse("2026-08-10T12:00:00Z");

        PaymentInstruction instruction = new PaymentInstruction(
                id,
                amount,
                currency,
                recipientAccountId,
                status,
                createdAt);

        assertEquals(id, instruction.id());
        assertEquals(amount, instruction.amount());

        assertEquals(currency, instruction.currency());
        assertEquals(recipientAccountId, instruction.recipientAccountId());

        assertEquals(status, instruction.status());
        assertEquals(createdAt, instruction.createdAt());
    }

    @Test
    void rejectsZeroAmount() {
        UUID id = UUID.fromString("aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa");
        BigDecimal amount = BigDecimal.ZERO;
        Currency currency = Currency.getInstance("USD");
        String recipientAccountId = "recipient-123";
        PaymentInstructionStatus status = PaymentInstructionStatus.PENDING;
        Instant createdAt = Instant.parse("2026-08-10T12:00:00Z");

        assertThrows(IllegalArgumentException.class, () -> new PaymentInstruction(
                id,
                amount,
                currency,
                recipientAccountId,
                status,
                createdAt));
    }

    @Test
    void rejectsNegativeAmount() {
        UUID id = UUID.fromString("aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa");
        BigDecimal amount = new BigDecimal("-0.01");
        Currency currency = Currency.getInstance("USD");
        String recipientAccountId = "recipient-123";
        PaymentInstructionStatus status = PaymentInstructionStatus.PENDING;
        Instant createdAt = Instant.parse("2026-08-10T12:00:00Z");

        assertThrows(IllegalArgumentException.class, () -> new PaymentInstruction(
                id,
                amount,
                currency,
                recipientAccountId,
                status,
                createdAt));
    }
}
