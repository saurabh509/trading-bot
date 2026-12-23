package com.tradingbot.strategy;

import com.tradingbot.domain.Candle;
import com.tradingbot.domain.TradeSignal;
import java.util.List;
import java.util.Optional;

public interface TradingStrategy {
    Optional<TradeSignal> evaluate(String symbol, List<Candle> candles);
}
