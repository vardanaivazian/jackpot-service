package com.sporty.jackpotservice.service.reward;

import com.sporty.jackpotservice.exception.UnsupportedTypeException;
import com.sporty.jackpotservice.model.RewardType;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;

class RewardStrategyResolverTest {

    @Test
    void resolvesStrategyByType() {
        FixedRewardStrategy fixed = new FixedRewardStrategy();
        VariableRewardStrategy variable = new VariableRewardStrategy();

        RewardStrategyResolver resolver =
                new RewardStrategyResolver(List.of(fixed, variable));

        RewardStrategy strategy = resolver.resolve(RewardType.FIXED_PERCENTAGE);

        assertInstanceOf(FixedRewardStrategy.class, strategy);
    }

    @Test
    void throwsWhenStrategyMissing() {
        RewardStrategyResolver resolver =
                new RewardStrategyResolver(List.of());

        assertThrows(UnsupportedTypeException.class, () -> resolver.resolve(RewardType.FIXED_PERCENTAGE));
    }
}