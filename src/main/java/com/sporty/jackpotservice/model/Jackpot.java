package com.sporty.jackpotservice.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "jackpots")
public class Jackpot {

    @Id
    private String id;

    private BigDecimal poolAmount;

    private BigDecimal initialPoolAmount;

    @Enumerated(EnumType.STRING)
    private ContributionType contributionType;

    @Enumerated(EnumType.STRING)
    private RewardType rewardType;

    private BigDecimal fixedContributionPercent;

    private BigDecimal fixedRewardChancePercent;

    private BigDecimal variableMinContributionPercent;

    private BigDecimal variableMaxContributionPercent;

    private BigDecimal variableMinRewardChancePercent;

    private BigDecimal variableMaxRewardChancePercent;

    private BigDecimal rewardChanceMaxPoolLimit;
}
