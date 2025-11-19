package com.sporty.jackpotservice.api;

import com.sporty.jackpotservice.api.dto.BetEvaluationResponse;
import com.sporty.jackpotservice.api.dto.BetRequest;
import com.sporty.jackpotservice.kafka.BetConsumer;
import com.sporty.jackpotservice.kafka.BetProducer;
import com.sporty.jackpotservice.model.Bet;
import com.sporty.jackpotservice.model.JackpotReward;
import com.sporty.jackpotservice.service.jackpot.JackpotService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Optional;

@Slf4j
@RestController
@RequestMapping("/api/bets")
@RequiredArgsConstructor
public class BetController {

    private final BetProducer betProducer;
    private final BetConsumer betConsumer;
    private final JackpotService jackpotService;

    @PostMapping
    public ResponseEntity<Void> publishBet(@RequestBody final BetRequest request) {
        log.info("API: received bet publish request {}", request);

        final Bet bet = Bet.builder()
                .id(request.getBetId())
                .userId(request.getUserId())
                .jackpotId(request.getJackpotId())
                .amount(request.getAmount())
                .build();

        betProducer.publish(bet);
        betConsumer.consume(bet);

        return ResponseEntity.accepted().build();
    }

    @GetMapping("/{betId}/evaluate")
    public ResponseEntity<BetEvaluationResponse> evaluateBet(@PathVariable final String betId) {
        log.info("API: evaluating bet {}", betId);

        final Optional<JackpotReward> rewardOpt = jackpotService.evaluateBet(betId);

        if (rewardOpt.isEmpty()) {
            final BetEvaluationResponse response = BetEvaluationResponse.builder()
                    .betId(betId)
                    .jackpotId(null)
                    .jackpotWin(false)
                    .rewardAmount(BigDecimal.ZERO)
                    .build();
            return ResponseEntity.ok(response);
        }
        final JackpotReward reward = rewardOpt.get();
        final BetEvaluationResponse response = BetEvaluationResponse.builder()
                .betId(reward.getBetId())
                .jackpotId(reward.getJackpotId())
                .jackpotWin(true)
                .rewardAmount(reward.getJackpotRewardAmount())
                .build();

        return ResponseEntity.ok(response);
    }
}
