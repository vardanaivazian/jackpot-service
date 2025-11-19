package com.sporty.jackpotservice.util;

import lombok.experimental.UtilityClass;

import java.math.BigDecimal;

@UtilityClass
public class GeneralUtils {

    public static BigDecimal defaultIfNull(final BigDecimal value, final BigDecimal defaultValue) {
        return value != null ? value : defaultValue;
    }
}
