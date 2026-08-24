package spring.code.project.stockproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import spring.code.project.stockproject.entity.FavoriteStockEntity;

public interface StockRepository extends JpaRepository<FavoriteStockEntity, Long> {
    boolean existsBySymbol(String symbol);
}
