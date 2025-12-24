package com.market.stock.service;

import com.market.stock.dto.StockResponse;
import com.market.stock.entity.Stock;
import com.market.stock.repository.StockRepository;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StockService {

    private final StockRepository repository;
    private final StockPriceCacheService priceCache;

    public StockService(StockRepository repository, StockPriceCacheService priceCache) {
        this.repository = repository;
        this.priceCache = priceCache;
    }

    @Cacheable(value = "stocks")
    public List<Stock> getAllStocks() {
        return repository.findAll();
    }

    public StockResponse getStockSymbol(String symbol){
        Stock stock=repository.findBySymbol(symbol)
                .orElseThrow(()->new RuntimeException("Stock not found"));
        Double price=priceCache.getPrice(symbol);
        return new StockResponse(stock.getSymbol(),stock.getName(),stock.getExchange(),price);
    }
}
