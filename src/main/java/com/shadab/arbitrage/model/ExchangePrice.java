package com.shadab.arbitrage.model;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
@Entity @Table(name="exchange_prices")
public class ExchangePrice {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String symbol;
 @Column(nullable=false) private String exchangeName;
 @Column(nullable=false, precision=19, scale=8) private BigDecimal price;
 @Column(nullable=false) private LocalDateTime updatedAt;
 protected ExchangePrice() {}
 public ExchangePrice(String s,String e,BigDecimal p){symbol=s.toUpperCase();exchangeName=e;price=p;updatedAt=LocalDateTime.now();}
 @PreUpdate public void touch(){updatedAt=LocalDateTime.now();}
 public Long getId(){return id;} public String getSymbol(){return symbol;} public String getExchangeName(){return exchangeName;} public BigDecimal getPrice(){return price;} public LocalDateTime getUpdatedAt(){return updatedAt;}
}