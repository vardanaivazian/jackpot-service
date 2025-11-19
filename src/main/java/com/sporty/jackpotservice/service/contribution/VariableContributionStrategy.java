package com.sporty.jackpotservice.service.contribution;

import com.sporty.jackpotservice.model.Bet;
import com.sporty.jackpotservice.model.ContributionType;
import com.sporty.jackpotservice.model.Jackpot;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;

import static com.sporty.jackpotservice.util.GeneralUtils.defaultIfNull;

@Component
public class VariableContributionStrategy implements ContributionStrategy {

    @Override
    public ContributionType getType() {
        return ContributionType.VARIABLE_PERCENTAGE;
    }

    @Override
    public BigDecimal calculateContribution(final Bet bet, final Jackpot jackpot) {
        final BigDecimal min = defaultIfNull(jackpot.getVariableMinContributionPercent(), new BigDecimal("0.01"));
        final BigDecimal max = defaultIfNull(jackpot.getVariableMaxContributionPercent(), new BigDecimal("0.10"));
        final BigDecimal pool = jackpot.getPoolAmount();
        final BigDecimal limit = defaultIfNull(jackpot.getRewardChanceMaxPoolLimit(), new BigDecimal("10000"));

        BigDecimal factor = pool.divide(limit, 4, RoundingMode.HALF_UP);
        if (factor.compareTo(BigDecimal.ONE) > 0) {
            factor = BigDecimal.ONE;
        }

        final BigDecimal diff = max.subtract(min);
        final BigDecimal contributionPercent = max.subtract(diff.multiply(factor));

        return bet.getAmount().multiply(contributionPercent);
    }
}
