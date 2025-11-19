package com.sporty.jackpotservice.api.dto;

import lombok.Builder;
import lombok.Value;

import java.math.BigDecimal;

@Value
@Builder
public class BetEvaluationResponse {

    String betId;
    String jackpotId;
    boolean jackpotWin;
    BigDecimal rewardAmount;
}