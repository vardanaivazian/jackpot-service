package com.sporty.jackpotservice.service.reward;

import com.sporty.jackpotservice.model.Bet;
import com.sporty.jackpotservice.model.Jackpot;
import com.sporty.jackpotservice.model.RewardType;

import java.math.BigDecimal;

public interface RewardStrategy {

    RewardType getType();

    boolean isWinner(final Bet bet, final Jackpot jackpot);

    BigDecimal calculateReward(final Jackpot jackpot);
}
