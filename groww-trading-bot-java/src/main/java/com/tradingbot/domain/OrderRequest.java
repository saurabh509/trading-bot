package com.tradingbot.domain;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public record OrderRequest(
        @NotBlank String symbol,
        @NotNull Side side,
        @Min(1) int quantity,
        @NotNull @DecimalMin("0.01") BigDecimal limitPrice
) { }
