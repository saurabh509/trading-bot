package dev.saurabh.tradingbot.risk;

import dev.saurabh.tradingbot.broker.OrderRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component
public class DefaultRiskManager implements RiskManager {
    private final BigDecimal maxOrderNotional;

    public DefaultRiskManager(@Value("${trading.risk.max-order-notional:10000}") BigDecimal maxOrderNotional) {
        this.maxOrderNotional = maxOrderNotional;
    }

    @Override
    public void validate(OrderRequest request) {
        if (request == null || request.symbol() == null || request.symbol().isBlank())
            throw new IllegalArgumentException("Symbol is required");
        if (request.side() == null) throw new IllegalArgumentException("Order side is required");
        if (request.quantity() <= 0) throw new IllegalArgumentException("Quantity must be positive");
        if (request.referencePrice() == null || request.referencePrice().signum() <= 0)
            throw new IllegalArgumentException("Reference price must be positive");
        BigDecimal notional = request.referencePrice().multiply(BigDecimal.valueOf(request.quantity()));
        if (notional.compareTo(maxOrderNotional) > 0)
            throw new IllegalArgumentException("Order exceeds configured notional limit");
    }
}
