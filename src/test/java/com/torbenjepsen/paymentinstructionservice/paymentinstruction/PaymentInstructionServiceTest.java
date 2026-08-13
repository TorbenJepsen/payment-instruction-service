package com.torbenjepsen.paymentinstructionservice.paymentinstruction;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.Currency;
import java.util.Optional;
import java.util.UUID;

class PaymentInstructionServiceTest {
    @Test
    void createsAndSavesPendingPaymentInstruction() {
        PaymentInstructionRepository repository = new InMemoryPaymentInstructionRepository();

        Instant now = Instant.parse("2026-08-10T12:00:00Z");
        Clock clock = Clock.fixed(now, ZoneOffset.UTC);
        UUID expectedId = UUID.fromString("bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbbb");

        PaymentInstructionIdGenerator idGenerator = () -> expectedId;

        PaymentInstructionService service =
                new PaymentInstructionService(clock, idGenerator, repository);

        BigDecimal amount = new BigDecimal("125.50");
        Currency currency = Currency.getInstance("USD");
        String recipientAccountId = "recipient-123";

        PaymentInstruction instruction = service.create(amount, currency, recipientAccountId);

        assertEquals(expectedId, instruction.id());
        assertEquals(amount, instruction.amount());
        assertEquals(currency, instruction.currency());
        assertEquals(recipientAccountId, instruction.recipientAccountId());
        assertEquals(PaymentInstructionStatus.PENDING, instruction.status());
        assertEquals(now, instruction.createdAt());
        assertEquals(Optional.of(instruction), repository.findById(expectedId));
    }
}
