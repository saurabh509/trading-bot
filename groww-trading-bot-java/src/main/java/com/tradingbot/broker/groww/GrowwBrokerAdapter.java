package com.tradingbot.broker.groww;

import com.tradingbot.broker.Broker;
import com.tradingbot.domain.OrderRequest;
import com.tradingbot.domain.OrderResult;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

/** Deliberately non-operational until the official Groww API contract and auth flow are configured. */
@Component
@Profile("live")
public class GrowwBrokerAdapter implements Broker {
    @Override
    public OrderResult placeOrder(OrderRequest request) {
        throw new UnsupportedOperationException(
                "Live trading is not implemented. Verify the current official Groww API, " +
                "authentication, order types and compliance requirements before enabling it.");
    }
}
