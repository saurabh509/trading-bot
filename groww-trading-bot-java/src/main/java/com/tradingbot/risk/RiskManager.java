package com.tradingbot.risk;

import com.tradingbot.domain.OrderRequest;
import java.math.BigDecimal;
import org.springframework.stereotype.Component;

@Component
public class RiskManager {
    private final RiskProperties properties;

    public RiskManager(RiskProperties properties) { this.properties = properties; }

    public void validate(OrderRequest request) {
        if (request.quantity() > properties.maxOrderQuantity()) {
            throw new IllegalArgumentException("Order quantity exceeds configured limit");
        }
        BigDecimal notional = request.limitPrice().multiply(BigDecimal.valueOf(request.quantity()));
        if (notional.compareTo(properties.maxOrderValue()) > 0) {
            throw new IllegalArgumentException("Order value exceeds configured limit");
        }
    }
}
