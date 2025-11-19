package com.sporty.jackpotservice.exception;

public class JackpotNotFoundException extends AppException {

    public JackpotNotFoundException(String jackpotId) {
        super("Jackpot not found: " + jackpotId);
    }
}