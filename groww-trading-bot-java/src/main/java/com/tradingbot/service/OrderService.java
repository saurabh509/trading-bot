package com.tradingbot.service;

import com.tradingbot.broker.Broker;
import com.tradingbot.domain.OrderRequest;
import com.tradingbot.domain.OrderResult;
import com.tradingbot.risk.RiskManager;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    private final Broker broker;
    private final RiskManager riskManager;

    public OrderService(Broker broker, RiskManager riskManager) {
        this.broker = broker;
        this.riskManager = riskManager;
    }

    public OrderResult placeOrder(OrderRequest request) {
        riskManager.validate(request);
        return broker.placeOrder(request);
    }
}
