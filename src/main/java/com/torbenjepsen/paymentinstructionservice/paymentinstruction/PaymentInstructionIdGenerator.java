package com.torbenjepsen.paymentinstructionservice.paymentinstruction;

import java.util.UUID;

@FunctionalInterface
public interface PaymentInstructionIdGenerator {
    UUID generate();
}
