package com.torbenjepsen.paymentinstructionservice.paymentinstruction;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Clock;
import java.util.UUID;

@Configuration
public class PaymentInstructionConfiguration {

    @Bean
    Clock clock() {
        return Clock.systemUTC();
    }

    @Bean
    PaymentInstructionIdGenerator paymentInstructionIdGenerator() {
        return UUID::randomUUID;
    }
}
