package com.tradingbot.domain;

import java.math.BigDecimal;
import java.time.Instant;

public record OrderResult(String orderId, String symbol, Side side, int quantity,
                          BigDecimal averagePrice, OrderStatus status, Instant createdAt,
                          String message) { }
