package com.tradingbot.domain;

import java.math.BigDecimal;
import java.time.Instant;

public record Candle(String symbol, Instant timestamp, BigDecimal open, BigDecimal high,
                     BigDecimal low, BigDecimal close, long volume) { }
