package com.sporty.jackpotservice.exception;

public class UnsupportedTypeException extends AppException {

    public UnsupportedTypeException(Enum<?> type) {
        super("Unsupported type: " + type);
    }
}