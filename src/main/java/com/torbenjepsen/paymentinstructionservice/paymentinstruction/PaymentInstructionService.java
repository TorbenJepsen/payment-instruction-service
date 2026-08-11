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

    public PaymentInstructionService(Clock clock, PaymentInstructionIdGenerator idGenerator) {
        this.clock = clock;
        this.idGenerator = idGenerator;
    }

    public PaymentInstruction create(
            BigDecimal amount, Currency currency, String recipientAccountId) {
        return new PaymentInstruction(
                idGenerator.generate(),
                amount,
                currency,
                recipientAccountId,
                PaymentInstructionStatus.PENDING,
                Instant.now(clock));
    }
}
