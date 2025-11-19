package com.sporty.jackpotservice.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "jackpot_contributions")
public class JackpotContribution {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String betId;

    private String userId;

    private String jackpotId;

    private BigDecimal stakeAmount;

    private BigDecimal contributionAmount;

    private BigDecimal currentJackpotAmount;

    private LocalDateTime createdAt;
}
