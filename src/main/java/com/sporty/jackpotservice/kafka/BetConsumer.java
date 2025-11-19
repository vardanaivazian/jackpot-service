package com.sporty.jackpotservice.kafka;

import com.sporty.jackpotservice.model.Bet;
import com.sporty.jackpotservice.service.jackpot.JackpotService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class BetConsumer {

    private final JackpotService jackpotService;

    public void consume(final Bet bet) {
        log.info("Mock Kafka Consumer: received bet {} from topic 'jackpot-bets'", bet.getId());
        jackpotService.processBet(bet);
    }
}