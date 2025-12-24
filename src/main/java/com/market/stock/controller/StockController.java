package com.market.stock.controller;

import com.market.stock.dto.StockResponse;
import com.market.stock.entity.Stock;
import com.market.stock.service.StockService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/stocks")
public class StockController {

    private final StockService service;

    public StockController(StockService service) {
        this.service = service;
    }

    @GetMapping
    public List<Stock> getAllStocks() {
        return service.getAllStocks();
    }

    @GetMapping("/{symbol}")
    public StockResponse getStockSymbol(@PathVariable String symbol) {
        return service.getStockSymbol(symbol);
    }

}
