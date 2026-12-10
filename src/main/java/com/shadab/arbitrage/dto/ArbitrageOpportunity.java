package com.shadab.arbitrage.dto;
import java.math.BigDecimal;
public record ArbitrageOpportunity(String symbol,String buyFromExchange,BigDecimal buyPrice,String sellAtExchange,BigDecimal sellPrice,BigDecimal priceDifference,BigDecimal potentialReturnPercent,String note) {}