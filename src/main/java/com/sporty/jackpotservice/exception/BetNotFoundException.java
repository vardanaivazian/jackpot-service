package com.sporty.jackpotservice.exception;

public class BetNotFoundException extends AppException {
    public BetNotFoundException(String betId) {
        super("Bet not found: " + betId);
    }
}
