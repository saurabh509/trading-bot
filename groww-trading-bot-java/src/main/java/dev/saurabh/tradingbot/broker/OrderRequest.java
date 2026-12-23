package dev.saurabh.tradingbot.broker;

import java.math.BigDecimal;

public record OrderRequest(String symbol, Side side, int quantity, BigDecimal referencePrice) {
    public enum Side { BUY, SELL }
}
