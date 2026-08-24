package spring.code.project.stockproject.dto;

import lombok.Builder;

@Builder
public record StockResponseDTO (
        String symbol,
        Double price,
        String latestTradingDay
) {}
