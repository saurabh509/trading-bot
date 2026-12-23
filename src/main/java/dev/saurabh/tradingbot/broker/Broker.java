package dev.saurabh.tradingbot.broker;

public interface Broker {
    OrderResult placeOrder(OrderRequest request);
}
