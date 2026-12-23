package com.tradingbot.domain;

import java.math.BigDecimal;
import java.time.Instant;

public record TradeSignal(String symbol, Side side, BigDecimal referencePrice,
                          String strategy, Instant generatedAt, String reason) { }
