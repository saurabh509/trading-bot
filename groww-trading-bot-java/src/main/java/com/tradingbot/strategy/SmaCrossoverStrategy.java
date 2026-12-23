package com.tradingbot.strategy;

import com.tradingbot.domain.Candle;
import com.tradingbot.domain.Side;
import com.tradingbot.domain.TradeSignal;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Component;

/** Educational example only. It does not establish a profitable trading strategy. */
@Component
public class SmaCrossoverStrategy implements TradingStrategy {
    private static final int SHORT_WINDOW = 5;
    private static final int LONG_WINDOW = 20;

    @Override
    public Optional<TradeSignal> evaluate(String symbol, List<Candle> candles) {
        if (candles == null || candles.size() < LONG_WINDOW + 1) return Optional.empty();
        List<Candle> ordered = candles.stream()
                .filter(c -> c.symbol().equalsIgnoreCase(symbol))
                .sorted((a, b) -> a.timestamp().compareTo(b.timestamp())).toList();
        if (ordered.size() < LONG_WINDOW + 1) return Optional.empty();

        BigDecimal previousShort = averageClose(ordered.subList(ordered.size() - SHORT_WINDOW - 1,
                ordered.size() - 1));
        BigDecimal previousLong = averageClose(ordered.subList(ordered.size() - LONG_WINDOW - 1,
                ordered.size() - 1));
        BigDecimal currentShort = averageClose(ordered.subList(ordered.size() - SHORT_WINDOW,
                ordered.size()));
        BigDecimal currentLong = averageClose(ordered.subList(ordered.size() - LONG_WINDOW,
                ordered.size()));

        Side side = null;
        if (previousShort.compareTo(previousLong) <= 0 && currentShort.compareTo(currentLong) > 0) side = Side.BUY;
        if (previousShort.compareTo(previousLong) >= 0 && currentShort.compareTo(currentLong) < 0) side = Side.SELL;
        if (side == null) return Optional.empty();

        Candle latest = ordered.get(ordered.size() - 1);
        return Optional.of(new TradeSignal(symbol, side, latest.close(), "SMA_CROSSOVER",
                Instant.now(), "Short SMA crossed the long SMA"));
    }

    private BigDecimal averageClose(List<Candle> candles) {
        BigDecimal sum = candles.stream().map(Candle::close).reduce(BigDecimal.ZERO, BigDecimal::add);
        return sum.divide(BigDecimal.valueOf(candles.size()), 8, java.math.RoundingMode.HALF_UP);
    }
}
