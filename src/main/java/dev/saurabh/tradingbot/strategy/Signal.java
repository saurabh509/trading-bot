package dev.saurabh.tradingbot.strategy;

import java.time.Instant;

public record Signal(String symbol, Action action, String reason, Instant generatedAt) {
    public enum Action { BUY, SELL, HOLD }
}
