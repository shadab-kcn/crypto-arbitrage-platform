package com.shadab.arbitrage.controller;
import com.shadab.arbitrage.dto.*;
import com.shadab.arbitrage.model.ExchangePrice;
import com.shadab.arbitrage.service.ArbitrageService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController @RequestMapping("/api") @CrossOrigin
public class PriceController {
 private final ArbitrageService service;
 public PriceController(ArbitrageService s){service=s;}
 @GetMapping("/prices") public List<ExchangePrice> prices(){return service.all();}
 @PostMapping("/prices") @ResponseStatus(HttpStatus.CREATED) public ExchangePrice add(@Valid @RequestBody PriceRequest q){return service.add(q);}
 @GetMapping("/opportunities/{symbol}") public ArbitrageOpportunity opportunity(@PathVariable String symbol){return service.opportunity(symbol);}
 @PostMapping("/demo-data") public Map<String,Integer> demo(){return Map.of("insertedRecords",service.seed());}
}