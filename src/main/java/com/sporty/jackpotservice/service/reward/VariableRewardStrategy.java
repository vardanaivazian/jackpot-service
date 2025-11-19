package com.sporty.jackpotservice.service.reward;

import com.sporty.jackpotservice.model.Bet;
import com.sporty.jackpotservice.model.Jackpot;
import com.sporty.jackpotservice.model.RewardType;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.concurrent.ThreadLocalRandom;

import static com.sporty.jackpotservice.util.GeneralUtils.defaultIfNull;


@Slf4j
@Component
public class VariableRewardStrategy implements RewardStrategy {

    @Override
    public RewardType getType() {
        return RewardType.VARIABLE_PERCENTAGE;
    }

    @Override
    public boolean isWinner(final Bet bet, final Jackpot jackpot) {
        final BigDecimal currentChance = calculateCurrentChance(jackpot);

        final double randomValue = ThreadLocalRandom.current().nextDouble();
        final double chanceDecimal = currentChance.doubleValue();

        final boolean isWin = randomValue < chanceDecimal;

        log.debug("Variable reward check - Bet: {}, Pool: {}, Chance: {}%, Random: {}, Winner: {}",
                bet.getId(), jackpot.getPoolAmount(),
                currentChance.multiply(BigDecimal.valueOf(100)), randomValue, isWin);

        return isWin;
    }

    @Override
    public BigDecimal calculateReward(final Jackpot jackpot) {
        return jackpot.getPoolAmount();
    }

    private BigDecimal calculateCurrentChance(final Jackpot jackpot) {
        final BigDecimal pool = jackpot.getPoolAmount();
        final BigDecimal limit = defaultIfNull(
                jackpot.getRewardChanceMaxPoolLimit(),
                new BigDecimal("10000")
        );

        if (pool.compareTo(limit) >= 0) {
            return BigDecimal.ONE;
        }

        final BigDecimal minChance = defaultIfNull(
                jackpot.getVariableMinRewardChancePercent(),
                new BigDecimal("0.01")
        );
        final BigDecimal maxChance = defaultIfNull(
                jackpot.getVariableMaxRewardChancePercent(),
                new BigDecimal("0.50")
        );

        final BigDecimal factor = pool.divide(limit, 4, RoundingMode.HALF_UP);

        final BigDecimal range = maxChance.subtract(minChance);
        final BigDecimal currentChance = minChance.add(range.multiply(factor));

        log.trace("Variable chance calculation - Pool: {}, Limit: {}, Factor: {}, Chance: {}%",
                pool, limit, factor, currentChance.multiply(BigDecimal.valueOf(100)));

        return currentChance;
    }
}