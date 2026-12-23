package com.tradingbot.broker;

import com.tradingbot.domain.OrderRequest;
import com.tradingbot.domain.OrderResult;

public interface Broker {
    OrderResult placeOrder(OrderRequest request);
}
