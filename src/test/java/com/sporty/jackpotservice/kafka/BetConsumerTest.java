package com.sporty.jackpotservice.kafka;

import com.sporty.jackpotservice.model.Bet;
import com.sporty.jackpotservice.service.jackpot.JackpotService;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

class BetConsumerTest {

    @Test
    void consumeDelegatesToJackpotService() {
        JackpotService jackpotService = mock(JackpotService.class);
        BetConsumer consumer = new BetConsumer(jackpotService);

        Bet bet = Bet.builder()
                .id("B1")
                .userId("U1")
                .jackpotId("J1")
                .amount(new BigDecimal("100"))
                .build();

        consumer.consume(bet);

        verify(jackpotService).processBet(bet);
    }
}