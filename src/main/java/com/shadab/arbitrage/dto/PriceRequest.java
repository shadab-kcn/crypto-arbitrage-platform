package com.shadab.arbitrage.dto;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
public record PriceRequest(@NotBlank @Size(max=15) String symbol,@NotBlank @Size(max=40) String exchangeName,@NotNull @DecimalMin("0.00000001") BigDecimal price) {}