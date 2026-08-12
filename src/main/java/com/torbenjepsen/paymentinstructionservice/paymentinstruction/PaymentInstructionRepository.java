package com.torbenjepsen.paymentinstructionservice.paymentinstruction;

import java.util.Optional;
import java.util.UUID;

public interface PaymentInstructionRepository {

    PaymentInstruction save(PaymentInstruction instruction);

    Optional<PaymentInstruction> findById(UUID id);
}
