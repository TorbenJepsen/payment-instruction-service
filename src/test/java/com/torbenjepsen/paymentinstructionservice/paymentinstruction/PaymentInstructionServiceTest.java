package com.torbenjepsen.paymentinstructionservice.paymentinstruction;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.Currency;
import java.util.UUID;

import org.junit.jupiter.api.Test;

class PaymentInstructionServiceTest {
    @Test
    void createsPendingPaymentInstruction() {
        // Arrange
        Instant now = Instant.parse("2026-08-10T12:00:00Z");
        Clock clock = Clock.fixed(now, ZoneOffset.UTC);
        UUID expectedId = UUID.fromString("bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbbb");

        PaymentInstructionIdGenerator idGenerator = () -> expectedId;

        PaymentInstructionService service = new PaymentInstructionService(clock, idGenerator);

        BigDecimal amount = new BigDecimal("125.50");
        Currency currency = Currency.getInstance("USD");
        String recipientAccountId = "recipient-123";

        // Act
        PaymentInstruction instruction = service.create(amount, currency, recipientAccountId);

        // Assert
        assertEquals(expectedId, instruction.id());
        assertEquals(amount, instruction.amount());
        assertEquals(currency, instruction.currency());
        assertEquals(
                recipientAccountId,
                instruction.recipientAccountId());
        assertEquals(
                PaymentInstructionStatus.PENDING,
                instruction.status());
        assertEquals(now, instruction.createdAt());
    }
}
