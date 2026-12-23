package dev.saurabh.tradingbot.risk;

import dev.saurabh.tradingbot.broker.OrderRequest;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

class DefaultRiskManagerTest {
    private final DefaultRiskManager riskManager = new DefaultRiskManager(new BigDecimal("10000"));

    @Test
    void acceptsOrderWithinLimit() {
        assertDoesNotThrow(() -> riskManager.validate(
            new OrderRequest("RELIANCE", OrderRequest.Side.BUY, 2, new BigDecimal("1000"))
        ));
    }

    @Test
    void rejectsOrderAboveLimit() {
        assertThrows(IllegalArgumentException.class, () -> riskManager.validate(
            new OrderRequest("RELIANCE", OrderRequest.Side.BUY, 11, new BigDecimal("1000"))
        ));
    }

    @Test
    void rejectsNonPositiveQuantity() {
        assertThrows(IllegalArgumentException.class, () -> riskManager.validate(
            new OrderRequest("RELIANCE", OrderRequest.Side.BUY, 0, new BigDecimal("1000"))
        ));
    }
}
