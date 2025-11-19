package com.sporty.jackpotservice.repository;

import com.sporty.jackpotservice.model.Jackpot;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JackpotRepository extends JpaRepository<Jackpot, String> {
}
