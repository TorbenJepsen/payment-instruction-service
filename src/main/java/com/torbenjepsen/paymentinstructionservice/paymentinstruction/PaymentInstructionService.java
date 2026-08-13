package com.torbenjepsen.paymentinstructionservice.paymentinstruction;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.Instant;
import java.util.Currency;

@Service
public class PaymentInstructionService {
    private final Clock clock;
    private final PaymentInstructionIdGenerator idGenerator;
    private final PaymentInstructionRepository repository;

    public PaymentInstructionService(
            Clock clock,
            PaymentInstructionIdGenerator idGenerator,
            PaymentInstructionRepository repository) {
        this.clock = clock;
        this.idGenerator = idGenerator;
        this.repository = repository;
    }

    public PaymentInstruction create(
            BigDecimal amount, Currency currency, String recipientAccountId) {
        PaymentInstruction instruction =
                new PaymentInstruction(
                        idGenerator.generate(),
                        amount,
                        currency,
                        recipientAccountId,
                        PaymentInstructionStatus.PENDING,
                        Instant.now(clock));

        return repository.save(instruction);
    }
}
