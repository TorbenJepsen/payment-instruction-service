package com.torbenjepsen.paymentinstructionservice.paymentinstruction;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.util.Currency;

public record CreatePaymentInstructionRequest(
        @NotNull @Positive BigDecimal amount,
        @NotNull Currency currency,
        @NotBlank String recipientAccountId) {}
