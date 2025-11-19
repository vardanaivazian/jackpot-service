package com.sporty.jackpotservice.service.jackpot;

import com.sporty.jackpotservice.model.*;
import com.sporty.jackpotservice.repository.BetRepository;
import com.sporty.jackpotservice.repository.JackpotContributionRepository;
import com.sporty.jackpotservice.repository.JackpotRepository;
import com.sporty.jackpotservice.repository.JackpotRewardRepository;
import com.sporty.jackpotservice.service.contribution.ContributionStrategy;
import com.sporty.jackpotservice.service.contribution.ContributionStrategyResolver;
import com.sporty.jackpotservice.service.reward.RewardStrategy;
import com.sporty.jackpotservice.service.reward.RewardStrategyResolver;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class JackpotServiceImplTest {

    @Mock
    private BetRepository betRepository;

    @Mock
    private JackpotRepository jackpotRepository;

    @Mock
    private JackpotContributionRepository contributionRepository;

    @Mock
    private JackpotRewardRepository rewardRepository;

    @Mock
    private ContributionStrategyResolver contributionStrategyResolver;

    @Mock
    private RewardStrategyResolver rewardStrategyResolver;

    @Mock
    private ContributionStrategy contributionStrategy;

    @Mock
    private RewardStrategy rewardStrategy;

    @InjectMocks
    private JackpotServiceImpl jackpotService;

    @Test
    void processBet_updatesJackpotPoolAndSavesContribution() {
        final Bet bet = Bet.builder()
                .id("B1")
                .userId("U1")
                .jackpotId("J1")
                .amount(new BigDecimal("100"))
                .build();

        final Jackpot jackpot = Jackpot.builder()
                .id("J1")
                .poolAmount(new BigDecimal("500"))
                .initialPoolAmount(new BigDecimal("500"))
                .contributionType(ContributionType.FIXED_PERCENTAGE)
                .build();

        when(jackpotRepository.findById("J1")).thenReturn(Optional.of(jackpot));
        when(contributionStrategyResolver.resolve(ContributionType.FIXED_PERCENTAGE))
                .thenReturn(contributionStrategy);
        when(contributionStrategy.calculateContribution(bet, jackpot))
                .thenReturn(new BigDecimal("10"));

        jackpotService.processBet(bet);

        final ArgumentCaptor<Jackpot> jackpotCaptor = ArgumentCaptor.forClass(Jackpot.class);
        verify(jackpotRepository, atLeastOnce()).save(jackpotCaptor.capture());
        final Jackpot savedJackpot = jackpotCaptor.getValue();
        assertEquals(new BigDecimal("510"), savedJackpot.getPoolAmount());

        final ArgumentCaptor<JackpotContribution> contribCaptor =
                ArgumentCaptor.forClass(JackpotContribution.class);
        verify(contributionRepository).save(contribCaptor.capture());
        final JackpotContribution savedContribution = contribCaptor.getValue();

        assertEquals("B1", savedContribution.getBetId());
        assertEquals("U1", savedContribution.getUserId());
        assertEquals("J1", savedContribution.getJackpotId());
        assertEquals(new BigDecimal("100"), savedContribution.getStakeAmount());
        assertEquals(new BigDecimal("10"), savedContribution.getContributionAmount());
        assertEquals(new BigDecimal("510"), savedContribution.getCurrentJackpotAmount());
        assertNotNull(savedContribution.getCreatedAt());
    }

    @Test
    void evaluateBet_whenWinner_createsRewardAndResetsJackpot() {
        final String betId = "B2";

        final Bet bet = Bet.builder()
                .id(betId)
                .userId("U2")
                .jackpotId("J2")
                .amount(new BigDecimal("50"))
                .build();

        final Jackpot jackpot = Jackpot.builder()
                .id("J2")
                .poolAmount(new BigDecimal("1000"))
                .initialPoolAmount(new BigDecimal("200"))
                .rewardType(RewardType.FIXED_PERCENTAGE)
                .build();

        when(rewardRepository.findByBetId(betId)).thenReturn(Optional.empty());
        when(betRepository.findById(betId)).thenReturn(Optional.of(bet));
        when(jackpotRepository.findById("J2")).thenReturn(Optional.of(jackpot));
        when(rewardStrategyResolver.resolve(RewardType.FIXED_PERCENTAGE))
                .thenReturn(rewardStrategy);
        when(rewardStrategy.isWinner(bet, jackpot)).thenReturn(true);
        when(rewardStrategy.calculateReward(jackpot)).thenReturn(new BigDecimal("1000"));

        final Optional<JackpotReward> rewardOpt = jackpotService.evaluateBet(betId);

        assertTrue(rewardOpt.isPresent());
        final JackpotReward reward = rewardOpt.get();
        assertNotNull(reward);
        assertEquals("B2", reward.getBetId());
        assertEquals("U2", reward.getUserId());
        assertEquals("J2", reward.getJackpotId());
        assertEquals(new BigDecimal("1000"), reward.getJackpotRewardAmount());
        assertNotNull(reward.getCreatedAt());

        final ArgumentCaptor<Jackpot> jackpotCaptor = ArgumentCaptor.forClass(Jackpot.class);
        verify(jackpotRepository, atLeastOnce()).save(jackpotCaptor.capture());
        final Jackpot savedJackpot = jackpotCaptor.getValue();
        assertEquals(new BigDecimal("200"), savedJackpot.getPoolAmount());

        verify(rewardRepository).save(any(JackpotReward.class));
    }
}