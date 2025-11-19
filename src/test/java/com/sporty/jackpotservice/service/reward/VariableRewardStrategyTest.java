package com.sporty.jackpotservice.service.reward;

import com.sporty.jackpotservice.model.Bet;
import com.sporty.jackpotservice.model.Jackpot;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class VariableRewardStrategyTest {

    private final VariableRewardStrategy strategy = new VariableRewardStrategy();

    @Test
    void winsAlwaysWhenPoolAtOrAboveLimit() {
        Bet bet = Bet.builder().id("B1").build();

        Jackpot jackpot = Jackpot.builder()
                .poolAmount(new BigDecimal("10000"))
                .rewardChanceMaxPoolLimit(new BigDecimal("10000"))
                .variableMinRewardChancePercent(new BigDecimal("0.01"))
                .variableMaxRewardChancePercent(new BigDecimal("0.50"))
                .build();

        boolean winner = strategy.isWinner(bet, jackpot);

        assertTrue(winner);
    }

    @Test
    void neverWinsWhenChanceAlwaysZero() {
        Bet bet = Bet.builder().id("B2").build();

        Jackpot jackpot = Jackpot.builder()
                .poolAmount(new BigDecimal("1000"))
                .rewardChanceMaxPoolLimit(new BigDecimal("10000"))
                .variableMinRewardChancePercent(BigDecimal.ZERO)
                .variableMaxRewardChancePercent(BigDecimal.ZERO)
                .build();

        boolean winner = strategy.isWinner(bet, jackpot);

        assertFalse(winner);
    }

    @Test
    void calculateRewardReturnsPoolAmount() {
        Jackpot jackpot = Jackpot.builder()
                .poolAmount(new BigDecimal("777"))
                .build();

        assertEquals(new BigDecimal("777"), strategy.calculateReward(jackpot));
    }
}