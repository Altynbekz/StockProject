package spring.code.project.stockproject.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record StockHistoryResponse(
        @JsonProperty("Meta Data") MetaData metaData,
        @JsonProperty("Time Series (Daily)") java.util.Map<String, DailyStockResponse> timeSeriesDaily
) {
    public record MetaData(
            @JsonProperty("1. Information") String information,
            @JsonProperty("2. Symbol") String symbol,
            @JsonProperty("3. Last Refreshed") String lastRefreshed,
            @JsonProperty("4. Output Size") String outputSize,
            @JsonProperty("5. Time Zone") String timeZone
    ) {}

    public record DailyStockResponse(
                @JsonProperty("1. open") Double open,
                @JsonProperty("2. high") Double high,
                @JsonProperty("3. low") Double low,
                @JsonProperty("4. close") Double close,
                @JsonProperty("5. volume") Long volume)
    {}
}
