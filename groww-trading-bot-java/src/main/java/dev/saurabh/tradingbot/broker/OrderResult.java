package dev.saurabh.tradingbot.broker;

import java.math.BigDecimal;
import java.time.Instant;

public record OrderResult(String orderId, String symbol, OrderRequest.Side side,
                          int quantity, BigDecimal executedPrice, String status, Instant createdAt) {}
