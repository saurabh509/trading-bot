package com.tradingbot.broker.paper;

import static org.junit.jupiter.api.Assertions.*;
import com.tradingbot.domain.OrderRequest;
import com.tradingbot.domain.OrderStatus;
import com.tradingbot.domain.Side;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class PaperBrokerTest {
    @Test void simulatesFillWithoutLiveExecution() {
        var result = new PaperBroker().placeOrder(new OrderRequest("TEST", Side.BUY, 2, new BigDecimal("125")));
        assertEquals(OrderStatus.FILLED, result.status());
        assertTrue(result.orderId().startsWith("PAPER-"));
        assertTrue(result.message().contains("No real order"));
    }
}
