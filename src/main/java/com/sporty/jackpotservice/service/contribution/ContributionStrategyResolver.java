package com.sporty.jackpotservice.service.contribution;

import com.sporty.jackpotservice.exception.UnsupportedTypeException;
import com.sporty.jackpotservice.model.ContributionType;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Component
public class ContributionStrategyResolver {

    private final Map<ContributionType, ContributionStrategy> strategies;

    public ContributionStrategyResolver(final List<ContributionStrategy> strategies) {
        final Map<ContributionType, ContributionStrategy> map = new EnumMap<>(ContributionType.class);
        for (ContributionStrategy strategy : strategies) {
            final ContributionType type = strategy.getType();
            if (map.containsKey(type)) {
                log.warn("Duplicate contribution strategy for type {}", type);
            }
            map.put(type, strategy);
        }
        this.strategies = Map.copyOf(map);
    }

    public ContributionStrategy resolve(final ContributionType type) {
        final ContributionStrategy strategy = strategies.get(type);
        if (strategy == null) {
            throw new UnsupportedTypeException(type);
        }
        return strategy;
    }
}
