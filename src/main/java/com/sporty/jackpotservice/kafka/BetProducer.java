package com.sporty.jackpotservice.kafka;

import com.sporty.jackpotservice.model.Bet;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class BetProducer {

    public void publish(final Bet bet) {
        log.info("Mock Kafka Producer: sending bet {} to topic 'jackpot-bets'", bet.getId());
    }
}