package dev.saurabh.tradingbot.strategy;

import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;
import java.util.List;

@Component
public class SmaCrossoverStrategy implements TradingStrategy {
    private static final int SHORT_WINDOW = 5;
    private static final int LONG_WINDOW = 20;

    @Override
    public Signal evaluate(String symbol, List<BigDecimal> prices) {
        if (prices == null || prices.size() < LONG_WINDOW)
            return new Signal(symbol, Signal.Action.HOLD, "Insufficient candles for SMA calculation", Instant.now());

        BigDecimal shortSma = average(prices.subList(prices.size() - SHORT_WINDOW, prices.size()));
        BigDecimal longSma = average(prices.subList(prices.size() - LONG_WINDOW, prices.size()));
        int comparison = shortSma.compareTo(longSma);
        Signal.Action action = comparison > 0 ? Signal.Action.BUY
                : comparison < 0 ? Signal.Action.SELL : Signal.Action.HOLD;
        return new Signal(symbol, action,
                "Latest short SMA=" + shortSma + ", long SMA=" + longSma, Instant.now());
    }

    private BigDecimal average(List<BigDecimal> values) {
        BigDecimal sum = values.stream().reduce(BigDecimal.ZERO, BigDecimal::add);
        return sum.divide(BigDecimal.valueOf(values.size()), 4, RoundingMode.HALF_UP);
    }
}
