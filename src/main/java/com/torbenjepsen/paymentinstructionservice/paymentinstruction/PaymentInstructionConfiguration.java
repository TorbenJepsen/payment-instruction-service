package com.torbenjepsen.paymentinstructionservice.paymentinstruction;

import java.time.Clock;
import java.util.UUID;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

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
