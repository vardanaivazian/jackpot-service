package com.sporty.jackpotservice.service.reward;

import com.sporty.jackpotservice.exception.UnsupportedTypeException;
import com.sporty.jackpotservice.model.RewardType;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Component
public class RewardStrategyResolver {

    private final Map<RewardType, RewardStrategy> strategies;

    public RewardStrategyResolver(final List<RewardStrategy> strategies) {
        final Map<RewardType, RewardStrategy> map = new EnumMap<>(RewardType.class);
        for (RewardStrategy strategy : strategies) {
            final RewardType type = strategy.getType();
            if (map.containsKey(type)) {
                log.warn("Duplicate reward strategy for type {}", type);
            }
            map.put(type, strategy);
        }
        this.strategies = Map.copyOf(map);
    }

    public RewardStrategy resolve(final RewardType type) {
        final RewardStrategy strategy = strategies.get(type);
        if (strategy == null) {
            throw new UnsupportedTypeException(type);
        }
        return strategy;
    }
}
