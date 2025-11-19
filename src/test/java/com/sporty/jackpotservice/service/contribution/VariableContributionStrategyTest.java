package com.sporty.jackpotservice.service.contribution;

import com.sporty.jackpotservice.model.Bet;
import com.sporty.jackpotservice.model.Jackpot;
import com.sporty.jackpotservice.service.contribution.VariableContributionStrategy;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class VariableContributionStrategyTest {

    private final VariableContributionStrategy strategy = new VariableContributionStrategy();

    @Test
    void testVariableContribution_DecreasesAsPoolIncreases() {
        final Bet bet = Bet.builder().amount(new BigDecimal("100")).build();

        final Jackpot lowPool = Jackpot.builder()
                .poolAmount(new BigDecimal("1000"))
                .variableMinContributionPercent(new BigDecimal("0.01"))
                .variableMaxContributionPercent(new BigDecimal("0.10"))
                .rewardChanceMaxPoolLimit(new BigDecimal("10000"))
                .build();

        final Jackpot highPool = Jackpot.builder()
                .poolAmount(new BigDecimal("8000"))
                .variableMinContributionPercent(new BigDecimal("0.01"))
                .variableMaxContributionPercent(new BigDecimal("0.10"))
                .rewardChanceMaxPoolLimit(new BigDecimal("10000"))
                .build();

        final BigDecimal lowContribution = strategy.calculateContribution(bet, lowPool);
        final BigDecimal highContribution = strategy.calculateContribution(bet, highPool);

        assertTrue(lowContribution.compareTo(highContribution) > 0);
    }
}