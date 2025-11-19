package com.sporty.jackpotservice.service.reward;

import com.sporty.jackpotservice.model.Bet;
import com.sporty.jackpotservice.model.Jackpot;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class FixedRewardStrategyTest {

    private final FixedRewardStrategy strategy = new FixedRewardStrategy();

    @Test
    void neverWinsWhenChanceIsZero() {
        Bet bet = Bet.builder().id("B1").build();
        Jackpot jackpot = Jackpot.builder()
                .fixedRewardChancePercent(BigDecimal.ZERO)
                .build();

        boolean winner = strategy.isWinner(bet, jackpot);

        assertFalse(winner);
    }

    @Test
    void alwaysWinsWhenChanceIsOne() {
        Bet bet = Bet.builder().id("B2").build();
        Jackpot jackpot = Jackpot.builder()
                .fixedRewardChancePercent(BigDecimal.ONE)
                .build();

        boolean winner = strategy.isWinner(bet, jackpot);

        assertTrue(winner);
    }

    @Test
    void calculateRewardReturnsPoolAmount() {
        Jackpot jackpot = Jackpot.builder()
                .poolAmount(new BigDecimal("500"))
                .build();

        assertEquals(new BigDecimal("500"), strategy.calculateReward(jackpot));
    }
}