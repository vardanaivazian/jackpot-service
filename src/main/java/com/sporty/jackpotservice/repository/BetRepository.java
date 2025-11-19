package com.sporty.jackpotservice.repository;

import com.sporty.jackpotservice.model.Bet;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BetRepository extends JpaRepository<Bet, String> {
}
