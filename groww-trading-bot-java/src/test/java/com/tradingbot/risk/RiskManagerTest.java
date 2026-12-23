package com.tradingbot.risk;

import static org.junit.jupiter.api.Assertions.*;
import com.tradingbot.domain.OrderRequest;
import com.tradingbot.domain.Side;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class RiskManagerTest {
    private final RiskManager manager = new RiskManager(new RiskProperties(10, new BigDecimal("10000")));

    @Test void acceptsOrderWithinLimits() {
        assertDoesNotThrow(() -> manager.validate(new OrderRequest("TEST", Side.BUY, 5, new BigDecimal("100"))));
    }

    @Test void rejectsQuantityAboveLimit() {
        assertThrows(IllegalArgumentException.class,
                () -> manager.validate(new OrderRequest("TEST", Side.BUY, 11, new BigDecimal("10"))));
    }

    @Test void rejectsNotionalAboveLimit() {
        assertThrows(IllegalArgumentException.class,
                () -> manager.validate(new OrderRequest("TEST", Side.BUY, 10, new BigDecimal("1001"))));
    }
}
