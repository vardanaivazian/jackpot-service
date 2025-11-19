package com.sporty.jackpotservice.service.contribution;

import com.sporty.jackpotservice.model.Bet;
import com.sporty.jackpotservice.model.Jackpot;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FixedContributionStrategyTest {

    private final FixedContributionStrategy strategy = new FixedContributionStrategy();

    @Test
    void calculatesFixedContributionFromBetAmount() {
        final Bet bet = Bet.builder()
                .id("B1")
                .jackpotId("J1")
                .amount(new BigDecimal("100"))
                .build();

        final Jackpot jackpot = Jackpot.builder()
                .id("J1")
                .fixedContributionPercent(new BigDecimal("0.10"))
                .build();

        final BigDecimal contribution = strategy.calculateContribution(bet, jackpot);

        assertEquals(new BigDecimal("10.00"), contribution);
    }
}