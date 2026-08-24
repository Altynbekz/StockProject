package spring.code.project.stockproject.service;

import spring.code.project.stockproject.dto.*;

import java.util.List;

public interface IStockService {
    StockResponseDTO getStockForSymbol(String symbol);
    StockOverviewDTO getStockOverviewForSymbol(String symbol);
    List<DailyStockResponseDTO> getDailyStockForSymbol(String symbol, int days);
    List<FavoriteStockResponseDTO> getFavoriteStocks();
    FavoriteStockResponseDTO addFavoriteStock(FavoriteStockRequestDTO favoriteStockRequestDTO);
}
