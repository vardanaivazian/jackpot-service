package com.sporty.jackpotservice.service.contribution;

import com.sporty.jackpotservice.model.Bet;
import com.sporty.jackpotservice.model.ContributionType;
import com.sporty.jackpotservice.model.Jackpot;

import java.math.BigDecimal;

public interface ContributionStrategy {

    ContributionType getType();

    BigDecimal calculateContribution(final Bet bet, final Jackpot jackpot);
}
