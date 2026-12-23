package com.tradingbot.broker.paper;

import com.tradingbot.broker.Broker;
import com.tradingbot.domain.OrderRequest;
import com.tradingbot.domain.OrderResult;
import com.tradingbot.domain.OrderStatus;
import java.time.Instant;
import java.util.UUID;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("!live")
public class PaperBroker implements Broker {
    @Override
    public OrderResult placeOrder(OrderRequest request) {
        return new OrderResult("PAPER-" + UUID.randomUUID(), request.symbol(), request.side(),
                request.quantity(), request.limitPrice(), OrderStatus.FILLED, Instant.now(),
                "Simulated fill. No real order was sent.");
    }
}
