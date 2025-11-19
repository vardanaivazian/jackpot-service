package com.sporty.jackpotservice.service.contribution;

import com.sporty.jackpotservice.model.Bet;
import com.sporty.jackpotservice.model.ContributionType;
import com.sporty.jackpotservice.model.Jackpot;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

import static com.sporty.jackpotservice.util.GeneralUtils.defaultIfNull;

@Component
public class FixedContributionStrategy implements ContributionStrategy {

    @Override
    public ContributionType getType() {
        return ContributionType.FIXED_PERCENTAGE;
    }

    @Override
    public BigDecimal calculateContribution(final Bet bet, final Jackpot jackpot) {
        final BigDecimal percent = defaultIfNull(jackpot.getFixedContributionPercent(), BigDecimal.ZERO);
        return bet.getAmount().multiply(percent);
    }
}
