package dev.saurabh.tradingbot.execution;

import dev.saurabh.tradingbot.broker.*;
import dev.saurabh.tradingbot.risk.RiskManager;
import org.springframework.stereotype.Service;

@Service
public class OrderExecutionService {
    private final Broker broker;
    private final RiskManager riskManager;

    public OrderExecutionService(Broker broker, RiskManager riskManager) {
        this.broker = broker;
        this.riskManager = riskManager;
    }

    public OrderResult placePaperOrder(OrderRequest request) {
        riskManager.validate(request);
        return broker.placeOrder(request);
    }
}
