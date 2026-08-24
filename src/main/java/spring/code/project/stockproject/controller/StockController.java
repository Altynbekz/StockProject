package spring.code.project.stockproject.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import spring.code.project.stockproject.dto.*;
import spring.code.project.stockproject.service.IStockService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/stocks")
public class StockController {
    private final IStockService stockService;

    @GetMapping("/{symbol}")
    public StockResponseDTO getStockForSymbol(@PathVariable String symbol) {
        return stockService.getStockForSymbol(symbol.toUpperCase());
    }

    @GetMapping("/{symbol}/overview")
    public StockOverviewDTO getStockOverviewForSymbol(@PathVariable String symbol) {
        return stockService.getStockOverviewForSymbol(symbol);
    }

    @GetMapping("/{symbol}/daily")
    public List<DailyStockResponseDTO> getDailyStockForSymbol(@PathVariable String symbol, @RequestParam(defaultValue = "30") int days) {
        return stockService.getDailyStockForSymbol(symbol.toUpperCase(), days);
    }

    @GetMapping("/favorites")
    public List<FavoriteStockResponseDTO> getFavoriteStocks() {
        return stockService.getFavoriteStocks();
    }

    @PostMapping("/favorite")
    public ResponseEntity<?> addFavoriteStock(@RequestBody FavoriteStockRequestDTO favoriteStockRequestDTO) {
        FavoriteStockResponseDTO response = stockService.addFavoriteStock(favoriteStockRequestDTO);
        return ResponseEntity.ok(response);
    }

}
