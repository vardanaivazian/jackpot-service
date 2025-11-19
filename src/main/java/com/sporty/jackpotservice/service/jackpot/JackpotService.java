package com.sporty.jackpotservice.service.jackpot;

import com.sporty.jackpotservice.model.Bet;
import com.sporty.jackpotservice.model.JackpotReward;

import java.util.Optional;

public interface JackpotService {

    void processBet(Bet bet);

    Optional<JackpotReward> evaluateBet(String betId);
}
