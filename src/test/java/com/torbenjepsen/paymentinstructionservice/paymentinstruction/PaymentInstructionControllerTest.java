package com.torbenjepsen.paymentinstructionservice.paymentinstruction;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.http.MediaType.APPLICATION_JSON;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Currency;
import java.util.UUID;

@WebMvcTest(PaymentInstructionController.class)
public class PaymentInstructionControllerTest {

    @Autowired private MockMvc mockMvc;

    @MockitoBean private PaymentInstructionService paymentInstructionService;

    @Test
    void createsPaymentInstruction() throws Exception {
        UUID id = UUID.fromString("bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbbb");
        Instant createdAt = Instant.parse("2026-08-10T12:00:00Z");

        PaymentInstruction createdInstruction =
                new PaymentInstruction(
                        id,
                        new BigDecimal("125.50"),
                        Currency.getInstance("USD"),
                        "recipient-123",
                        PaymentInstructionStatus.PENDING,
                        createdAt);

        when(paymentInstructionService.create(
                        new BigDecimal("125.50"), Currency.getInstance("USD"), "recipient-123"))
                .thenReturn(createdInstruction);

        mockMvc.perform(
                        post("/api/payment-instructions")
                                .contentType(APPLICATION_JSON)
                                .content(
                                        """
                                            {
                                                "amount": 125.50,
                                                "currency": "USD",
                                                "recipientAccountId": "recipient-123"
                                            }
                                        """))
                .andExpect(status().isCreated())
                .andExpect(content().contentTypeCompatibleWith(APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(id.toString()))
                .andExpect(jsonPath("$.amount").value(125.50))
                .andExpect(jsonPath("$.currency").value("USD"))
                .andExpect(jsonPath("$.recipientAccountId").value("recipient-123"))
                .andExpect(jsonPath("$.status").value("PENDING"))
                .andExpect(jsonPath("$.createdAt").value(createdAt.toString()));

        verify(paymentInstructionService)
                .create(new BigDecimal("125.50"), Currency.getInstance("USD"), "recipient-123");
    }

    @Test
    void rejectsBlankRecipientAccountId() throws Exception {
        mockMvc.perform(
                        post("/api/payment-instructions")
                                .contentType(APPLICATION_JSON)
                                .content(
                                        """
                                        {
                                          "amount": 125.50,
                                          "currency": "USD",
                                          "recipientAccountId": " "
                                        }
                                        """))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(paymentInstructionService);
    }

    @Test
    void rejectsMissingAmount() throws Exception {
        mockMvc.perform(
                        post("/api/payment-instructions")
                                .contentType(APPLICATION_JSON)
                                .content(
                                        """
                                        {
                                          "currency": "USD",
                                          "recipientAccountId": "recipient-123"
                                        }
                                        """))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(paymentInstructionService);
    }

    @Test
    void rejectsZeroAmount() throws Exception {
        mockMvc.perform(
                        post("/api/payment-instructions")
                                .contentType(APPLICATION_JSON)
                                .content(
                                        """
                                        {
                                          "amount": 0,
                                          "currency": "USD",
                                          "recipientAccountId": "recipient-123"
                                        }
                                        """))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(paymentInstructionService);
    }

    @Test
    void rejectsMissingCurrency() throws Exception {
        mockMvc.perform(
                        post("/api/payment-instructions")
                                .contentType(APPLICATION_JSON)
                                .content(
                                        """
                                        {
                                          "amount": 125.50,
                                          "recipientAccountId": "recipient-123"
                                        }
                                        """))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(paymentInstructionService);
    }
}
