package com.shadab.arbitrage.repository;
import com.shadab.arbitrage.model.ExchangePrice;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface ExchangePriceRepository extends JpaRepository<ExchangePrice,Long>{
 List<ExchangePrice> findBySymbolIgnoreCaseOrderByPriceAsc(String symbol);
 List<ExchangePrice> findAllByOrderBySymbolAscExchangeNameAsc();
}