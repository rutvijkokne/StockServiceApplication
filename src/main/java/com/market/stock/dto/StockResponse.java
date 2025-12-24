package com.market.stock.dto;

public record StockResponse(String symbol, String name, String exchange, double price) {
}
