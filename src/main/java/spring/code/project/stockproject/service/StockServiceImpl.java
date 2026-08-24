package spring.code.project.stockproject.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import spring.code.project.stockproject.client.StockClient;
import spring.code.project.stockproject.dto.*;
import spring.code.project.stockproject.entity.FavoriteStockEntity;
import spring.code.project.stockproject.exceptions.DuplicateElementFound;
import spring.code.project.stockproject.repository.StockRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StockServiceImpl implements IStockService {

    private final StockClient stockClient;
    private final StockRepository stockRepository;

    @Override
    public StockResponseDTO getStockForSymbol(String symbol) {
        final AlphaVantageResponse response = stockClient.getStockQuote(symbol);
        return StockResponseDTO.builder().
                symbol(response.globalQuote().symbol()).
                price(Double.parseDouble(response.globalQuote().price())).
                latestTradingDay(response.globalQuote().latestTradingDay()).
                build();
    }

    public StockOverviewDTO getStockOverviewForSymbol(String symbol) {
        return stockClient.getStockOverview(symbol.toUpperCase());
    }

    public List<DailyStockResponseDTO> getDailyStockForSymbol(String symbol, int days) {
        StockHistoryResponse response = stockClient.getDailyStockData(symbol.toUpperCase());
        return response.timeSeriesDaily().entrySet().stream().
                limit(days).map(
                        entry ->{
                            var date = entry.getKey();
                            var data = entry.getValue();
                            return DailyStockResponseDTO.builder().
                                    date(date).
                                    open(Double.parseDouble(String.valueOf(data.open()))).
                                    high(Double.parseDouble(String.valueOf(data.high()))).
                                    low(Double.parseDouble(String.valueOf(data.low()))).
                                    close(Double.parseDouble(String.valueOf(data.close()))).
                                    volume(data.volume()).
                                    build();
                        }
                ).collect(Collectors.toList());
    }

    @Override
    public List<FavoriteStockResponseDTO> getFavoriteStocks() {
        return stockRepository.findAll().stream().
                map(stock -> FavoriteStockResponseDTO.builder().
                        id(stock.getId()).
                        symbol(stock.getSymbol()).
                        build()).
                collect(Collectors.toList());
    }

    public FavoriteStockResponseDTO addFavoriteStock(FavoriteStockRequestDTO favoriteStockRequestDTO) {
        String symbol = favoriteStockRequestDTO.getSymbol();
        StockResponseDTO stockResponseDTO = getStockForSymbol(symbol);

        if (stockRepository.existsBySymbol(symbol)) {
            throw new DuplicateElementFound("Stock with symbol " + symbol + " is already in favorites.");
        }

        FavoriteStockEntity favoriteStock = FavoriteStockEntity.builder().
                symbol(stockResponseDTO.symbol()).
                build();


        stockRepository.save(favoriteStock);

        return FavoriteStockResponseDTO.builder().
                id(favoriteStock.getId()).
                symbol(favoriteStock.getSymbol()).
                build();
    }
}
