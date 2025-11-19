package com.sporty.jackpotservice.service.contribution;

import com.sporty.jackpotservice.exception.UnsupportedTypeException;
import com.sporty.jackpotservice.model.ContributionType;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ContributionStrategyResolverTest {

    @Test
    void resolvesStrategyByType() {
        FixedContributionStrategy fixed = new FixedContributionStrategy();
        VariableContributionStrategy variable = new VariableContributionStrategy();

        ContributionStrategyResolver resolver =
                new ContributionStrategyResolver(List.of(fixed, variable));

        ContributionStrategy strategy = resolver.resolve(ContributionType.FIXED_PERCENTAGE);

        assertInstanceOf(FixedContributionStrategy.class, strategy);
    }

    @Test
    void throwsWhenStrategyMissing() {
        ContributionStrategyResolver resolver = new ContributionStrategyResolver(List.of());

        assertThrows(UnsupportedTypeException.class, () -> resolver.resolve(ContributionType.FIXED_PERCENTAGE));
    }
}