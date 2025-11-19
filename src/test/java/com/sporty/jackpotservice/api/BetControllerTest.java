package com.sporty.jackpotservice.api;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sporty.jackpotservice.api.dto.BetRequest;
import com.sporty.jackpotservice.kafka.BetConsumer;
import com.sporty.jackpotservice.kafka.BetProducer;
import com.sporty.jackpotservice.model.JackpotReward;
import com.sporty.jackpotservice.service.jackpot.JackpotService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(BetController.class)
class BetControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private BetProducer betProducer;

    @MockitoBean
    private BetConsumer betConsumer;

    @MockitoBean
    private JackpotService jackpotService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void publishBet_returnsAccepted() throws Exception {
        BetRequest request = new BetRequest();
        request.setBetId("B1");
        request.setUserId("U1");
        request.setJackpotId("J1");
        request.setAmount(new BigDecimal("100"));

        mockMvc.perform(post("/api/bets")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isAccepted());

        verify(betProducer).publish(any());
        verify(betConsumer).consume(any());
    }

    @Test
    void evaluateBet_whenWinner_returnsReward() throws Exception {
        JackpotReward reward = JackpotReward.builder()
                .id(1L)
                .betId("B1")
                .userId("U1")
                .jackpotId("J1")
                .jackpotRewardAmount(new BigDecimal("500"))
                .createdAt(LocalDateTime.now())
                .build();

        when(jackpotService.evaluateBet("B1")).thenReturn(Optional.of(reward));

        mockMvc.perform(get("/api/bets/B1/evaluate"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.betId").value("B1"))
                .andExpect(jsonPath("$.jackpotWin").value(true))
                .andExpect(jsonPath("$.rewardAmount").value(500));
    }
}