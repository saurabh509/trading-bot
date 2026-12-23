package dev.saurabh.tradingbot.risk;

import dev.saurabh.tradingbot.broker.OrderRequest;

public interface RiskManager {
    void validate(OrderRequest request);
}
