package com.sporty.jackpotservice.repository;

import com.sporty.jackpotservice.model.JackpotReward;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface JackpotRewardRepository extends JpaRepository<JackpotReward, Long> {

    Optional<JackpotReward> findByBetId(String betId);

}
