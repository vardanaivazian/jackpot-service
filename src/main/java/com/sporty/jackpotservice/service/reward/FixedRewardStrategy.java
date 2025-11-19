package com.sporty.jackpotservice.service.reward;

import com.sporty.jackpotservice.model.Bet;
import com.sporty.jackpotservice.model.Jackpot;
import com.sporty.jackpotservice.model.RewardType;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.concurrent.ThreadLocalRandom;

import static com.sporty.jackpotservice.util.GeneralUtils.defaultIfNull;

@Slf4j
@Component
public class FixedRewardStrategy implements RewardStrategy {

    @Override
    public RewardType getType() {
        return RewardType.FIXED_PERCENTAGE;
    }

    @Override
    public boolean isWinner(final Bet bet, final Jackpot jackpot) {
        final BigDecimal chancePercent = defaultIfNull(
                jackpot.getFixedRewardChancePercent(),
                BigDecimal.ZERO
        );

        final double randomValue = ThreadLocalRandom.current().nextDouble();
        final double chanceDecimal = chancePercent.doubleValue();
        final boolean isWin = randomValue < chanceDecimal;

        log.debug("Fixed reward check - Bet: {}, Chance: {}%, Random: {}, Winner: {}",
                bet.getId(),
                chancePercent.multiply(BigDecimal.valueOf(100)),
                randomValue,
                isWin);

        return isWin;
    }

    @Override
    public BigDecimal calculateReward(final Jackpot jackpot) {
        return jackpot.getPoolAmount();
    }
}