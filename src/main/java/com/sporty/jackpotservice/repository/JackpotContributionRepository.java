package com.sporty.jackpotservice.repository;

import com.sporty.jackpotservice.model.JackpotContribution;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JackpotContributionRepository extends JpaRepository<JackpotContribution, Long> {
}
