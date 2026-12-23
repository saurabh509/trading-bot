package dev.saurabh.tradingbot.broker;

import org.springframework.stereotype.Component;
import java.time.Instant;
import java.util.UUID;

@Component
public class PaperBroker implements Broker {
    @Override
    public OrderResult placeOrder(OrderRequest request) {
        return new OrderResult(
            "PAPER-" + UUID.randomUUID(), request.symbol(), request.side(),
            request.quantity(), request.referencePrice(), "SIMULATED", Instant.now()
        );
    }
}
