package com.torbenjepsen.paymentinstructionservice.paymentinstruction;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

public class InMemoryPaymentInstructionRepository implements PaymentInstructionRepository {

    private final Map<UUID, PaymentInstruction> instructions = new HashMap<>();

    @Override
    public PaymentInstruction save(PaymentInstruction instruction) {
        instructions.put(instruction.id(), instruction);
        return instruction;
    }

    @Override
    public Optional<PaymentInstruction> findById(UUID id) {
        PaymentInstruction instruction = instructions.get(id);
        return Optional.ofNullable(instruction);
    }
}
