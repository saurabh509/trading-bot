package dev.saurabh.tradingbot.strategy;

import java.util.List;
import java.math.BigDecimal;

public interface TradingStrategy {
    Signal evaluate(String symbol, List<BigDecimal> closingPrices);
}
