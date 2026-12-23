package com.tradingbot.strategy;

import static org.junit.jupiter.api.Assertions.*;
import com.tradingbot.domain.Candle;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import org.junit.jupiter.api.Test;

class SmaCrossoverStrategyTest {
    @Test void returnsEmptyWhenThereIsNotEnoughMarketData() {
        var result = new SmaCrossoverStrategy().evaluate("TEST", new ArrayList<Candle>());
        assertTrue(result.isEmpty());
    }

    @Test void returnsEmptyForInsufficientCandles() {
        var candles = new ArrayList<Candle>();
        for (int i = 0; i < 10; i++) {
            candles.add(new Candle("TEST", Instant.ofEpochSecond(i), BigDecimal.TEN,
                    BigDecimal.TEN, BigDecimal.TEN, BigDecimal.TEN, 100));
        }
        assertTrue(new SmaCrossoverStrategy().evaluate("TEST", candles).isEmpty());
    }
}
