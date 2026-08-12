package com.torbenjepsen.paymentinstructionservice.paymentinstruction;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Currency;
import java.util.Optional;
import java.util.UUID;

class InMemoryPaymentInstructionRepositoryTest {

    @Test
    void savesAndFindsPaymentInstructionById() {
        InMemoryPaymentInstructionRepository repository =
                new InMemoryPaymentInstructionRepository();

        UUID id = UUID.fromString("aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa");

        PaymentInstruction instruction =
                new PaymentInstruction(
                        id,
                        new BigDecimal("125.50"),
                        Currency.getInstance("USD"),
                        "recipient-123",
                        PaymentInstructionStatus.PENDING,
                        Instant.parse("2026-08-12T12:00:00Z"));

        repository.save(instruction);

        assertEquals(Optional.of(instruction), repository.findById(id));
    }

    @Test
    void returnsEmptyWhenPaymentInstructionDoesNotExist() {
        InMemoryPaymentInstructionRepository repository =
                new InMemoryPaymentInstructionRepository();

        UUID missingId = UUID.fromString("bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbbb");

        assertEquals(Optional.empty(), repository.findById(missingId));
    }
}
