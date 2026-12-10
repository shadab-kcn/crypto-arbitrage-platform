package com.shadab.arbitrage.service;
import com.shadab.arbitrage.dto.*;
import com.shadab.arbitrage.model.ExchangePrice;
import com.shadab.arbitrage.repository.ExchangePriceRepository;
import org.springframework.stereotype.Service;
import java.math.*;
import java.util.List;
@Service
public class ArbitrageService {
 private final ExchangePriceRepository repo;
 public ArbitrageService(ExchangePriceRepository r){repo=r;}
 public ExchangePrice add(PriceRequest q){return repo.save(new ExchangePrice(q.symbol(),q.exchangeName(),q.price()));}
 public List<ExchangePrice> all(){return repo.findAllByOrderBySymbolAscExchangeNameAsc();}
 public ArbitrageOpportunity opportunity(String symbol){
  List<ExchangePrice> p=repo.findBySymbolIgnoreCaseOrderByPriceAsc(symbol);
  if(p.size()<2) throw new IllegalArgumentException("At least two exchange prices are required for this symbol.");
  ExchangePrice low=p.get(0), high=p.get(p.size()-1);
  BigDecimal diff=high.getPrice().subtract(low.getPrice());
  BigDecimal pct=diff.divide(low.getPrice(),6,RoundingMode.HALF_UP).multiply(BigDecimal.valueOf(100)).setScale(2,RoundingMode.HALF_UP);
  return new ArbitrageOpportunity(low.getSymbol(),low.getExchangeName(),low.getPrice(),high.getExchangeName(),high.getPrice(),diff,pct,"Illustrative spread only; fees, slippage, liquidity and transfer time are excluded.");
 }
 public int seed(){if(repo.count()>0)return 0; repo.save(new ExchangePrice("BTC","DemoExchangeA",new BigDecimal("67000")));repo.save(new ExchangePrice("BTC","DemoExchangeB",new BigDecimal("67250")));repo.save(new ExchangePrice("ETH","DemoExchangeA",new BigDecimal("3500")));repo.save(new ExchangePrice("ETH","DemoExchangeB",new BigDecimal("3488")));return 4;}
}