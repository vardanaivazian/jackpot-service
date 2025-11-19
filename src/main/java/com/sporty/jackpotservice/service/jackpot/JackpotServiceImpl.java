package com.sporty.jackpotservice.service.jackpot;

import com.sporty.jackpotservice.exception.BetNotFoundException;
import com.sporty.jackpotservice.exception.JackpotNotFoundException;
import com.sporty.jackpotservice.model.Bet;
import com.sporty.jackpotservice.model.Jackpot;
import com.sporty.jackpotservice.model.JackpotContribution;
import com.sporty.jackpotservice.model.JackpotReward;
import com.sporty.jackpotservice.repository.BetRepository;
import com.sporty.jackpotservice.repository.JackpotContributionRepository;
import com.sporty.jackpotservice.repository.JackpotRepository;
import com.sporty.jackpotservice.repository.JackpotRewardRepository;
import com.sporty.jackpotservice.service.contribution.ContributionStrategy;
import com.sporty.jackpotservice.service.contribution.ContributionStrategyResolver;
import com.sporty.jackpotservice.service.reward.RewardStrategy;
import com.sporty.jackpotservice.service.reward.RewardStrategyResolver;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class JackpotServiceImpl implements JackpotService {

    private final BetRepository betRepository;
    private final JackpotRepository jackpotRepository;
    private final JackpotContributionRepository contributionRepository;
    private final JackpotRewardRepository rewardRepository;
    private final ContributionStrategyResolver contributionStrategyResolver;
    private final RewardStrategyResolver rewardStrategyResolver;

    @Override
    public void processBet(final Bet bet) {
        log.info("Processing bet: betId={}, userId={}, jackpotId={}, amount={}",
                bet.getId(), bet.getUserId(), bet.getJackpotId(), bet.getAmount());

        betRepository.save(bet);

        final Jackpot jackpot = jackpotRepository.findById(bet.getJackpotId())
                .orElseThrow(() -> new JackpotNotFoundException(bet.getJackpotId()));

        final ContributionStrategy contributionStrategy =
                contributionStrategyResolver.resolve(jackpot.getContributionType());

        final BigDecimal contribution = contributionStrategy.calculateContribution(bet, jackpot);
        final BigDecimal newPool = jackpot.getPoolAmount().add(contribution);

        jackpot.setPoolAmount(newPool);
        jackpotRepository.save(jackpot);

        log.info("Jackpot {} pool updated to {} (contribution={})",
                jackpot.getId(), newPool, contribution);

        final JackpotContribution contributionEntity = JackpotContribution.builder()
                .betId(bet.getId())
                .userId(bet.getUserId())
                .jackpotId(bet.getJackpotId())
                .stakeAmount(bet.getAmount())
                .contributionAmount(contribution)
                .currentJackpotAmount(newPool)
                .createdAt(LocalDateTime.now())
                .build();

        contributionRepository.save(contributionEntity);
        log.debug("Saved jackpot contribution entity for bet {}", bet.getId());
    }

    @Override
    public Optional<JackpotReward> evaluateBet(final String betId) {
        log.info("Evaluating jackpot reward for bet {}", betId);

        final Optional<JackpotReward> existing = rewardRepository.findByBetId(betId);
        if (existing.isPresent()) {
            log.info("Bet {} already evaluated, returning existing reward", betId);
            return existing;
        }

        final Bet bet = betRepository.findById(betId)
                .orElseThrow(() -> new BetNotFoundException(betId));

        final Jackpot jackpot = jackpotRepository.findById(bet.getJackpotId())
                .orElseThrow(() -> new JackpotNotFoundException(bet.getJackpotId()));

        final RewardStrategy rewardStrategy =
                rewardStrategyResolver.resolve(jackpot.getRewardType());

        final boolean winner = rewardStrategy.isWinner(bet, jackpot);
        log.info("Bet {} winning result: {}", betId, winner);

        if (!winner) {
            return Optional.empty();
        }

        final BigDecimal rewardAmount = rewardStrategy.calculateReward(jackpot);

        final JackpotReward reward = JackpotReward.builder()
                .betId(bet.getId())
                .userId(bet.getUserId())
                .jackpotId(bet.getJackpotId())
                .jackpotRewardAmount(rewardAmount)
                .createdAt(LocalDateTime.now())
                .build();

        rewardRepository.save(reward);

        log.info("Bet {} won jackpot {} amount {}", betId, jackpot.getId(), rewardAmount);

        jackpot.setPoolAmount(jackpot.getInitialPoolAmount());
        jackpotRepository.save(jackpot);

        log.info("Jackpot {} reset to initial pool {}", jackpot.getId(), jackpot.getInitialPoolAmount());

        return Optional.of(reward);
    }
}