package com.tradingbot.risk;

import java.math.BigDecimal;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "trading.risk")
public record RiskProperties(int maxOrderQuantity, BigDecimal maxOrderValue) { }
