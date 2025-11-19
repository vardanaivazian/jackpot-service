package com.sporty.jackpotservice.exception;

import com.sporty.jackpotservice.api.BetController;
import com.sporty.jackpotservice.kafka.BetConsumer;
import com.sporty.jackpotservice.kafka.BetProducer;
import com.sporty.jackpotservice.service.jackpot.JackpotService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(BetController.class)
class GlobalExceptionHandlerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private BetProducer betProducer;

    @MockitoBean
    private BetConsumer betConsumer;

    @MockitoBean
    private JackpotService jackpotService;

    @Test
    void betNotFoundReturns404() throws Exception {
        when(jackpotService.evaluateBet("UNKNOWN"))
                .thenThrow(new BetNotFoundException("UNKNOWN"));

        mockMvc.perform(get("/api/bets/UNKNOWN/evaluate"))
                .andExpect(status().isNotFound())
                .andExpect(content().string("Bet not found: UNKNOWN"));
    }
}