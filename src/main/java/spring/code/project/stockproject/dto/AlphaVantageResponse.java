package spring.code.project.stockproject.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;


public record AlphaVantageResponse (
        @JsonProperty("Global Quote") GlobalQuote globalQuote
){
    public record GlobalQuote(
            @JsonProperty("01. symbol") String symbol,
            @JsonProperty("05. price") String price,
            @JsonProperty("07. latest trading day") String latestTradingDay

    ){}
}
