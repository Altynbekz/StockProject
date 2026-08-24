package spring.code.project.stockproject.client;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import spring.code.project.stockproject.dto.*;
import spring.code.project.stockproject.exceptions.ResourceNotFoundException;

@Service
@RequiredArgsConstructor
public class StockClient {
    private final WebClient webClient;

    @Value("${alpha.vantage.api.key}")
    private String apiKey;

    public AlphaVantageResponse getStockQuote(String symbol){
        AlphaVantageResponse response =  webClient.get().uri(
                uriBuilder -> uriBuilder
                        .queryParam("function", "GLOBAL_QUOTE")
                        .queryParam("symbol", symbol)
                        .queryParam("apikey", apiKey)
                        .build()
        ).retrieve().
                bodyToMono(AlphaVantageResponse.class).
                block();

        if(     response == null ||
                response.globalQuote() == null ||
                response.globalQuote().symbol() == null ||
                response.globalQuote().price() == null
        ){
            throw new ResourceNotFoundException("No stock quote data found for symbol: " + symbol);
        }
        return response;
    }

    public StockOverviewDTO getStockOverview(String symbol){
        StockOverviewDTO response = webClient.get().uri(
                uriBuilder -> uriBuilder
                        .queryParam("function", "OVERVIEW")
                        .queryParam("symbol", symbol)
                        .queryParam("apikey", apiKey)
                        .build()
        ).retrieve().
                bodyToMono(StockOverviewDTO.class).
                block();

        if(
                response == null ||
                response.symbol() == null ||
                response.name() == null
        ){
            throw new ResourceNotFoundException("No stock overview data found for symbol: " + symbol);
        }
        return response;
    }

    public StockHistoryResponse getDailyStockData(String symbol) {
        StockHistoryResponse response =  webClient.get().uri(
                uriBuilder -> uriBuilder
                        .queryParam("function", "TIME_SERIES_DAILY")
                        .queryParam("symbol", symbol)
                        .queryParam("apikey", apiKey)
                        .build()
        ).retrieve().
                bodyToMono(StockHistoryResponse.class).
                block();

        if(
                response == null || response.metaData() == null || response.timeSeriesDaily() == null || response.timeSeriesDaily().isEmpty()
        ){
            throw new ResourceNotFoundException("No stock history data found for symbol: " + symbol);
        }
        return response;
    }
}
