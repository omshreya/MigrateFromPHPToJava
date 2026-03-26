package com.empower.stock.repository;

import com.empower.stock.entity.Stock;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

/**
 * Stock Repository
 *
 * Spring Data JPA repository for Stock entity.
 * Provides CRUD operations and custom query methods for stock management.
 *
 * JpaRepository provides:
 * - save(Stock) - Create or update
 * - findById(Long) - Find by primary key
 * - findAll() - Get all stocks
 * - delete(Stock) - Delete stock
 * - deleteById(Long) - Delete by ID
 *
 * Custom methods:
 * - findByMonth(String) - Find stock by month
 * - findAllByCompanyId(Long) - Get all stocks for a company
 * - deleteByMonth(String) - Delete stock by month
 */
@Repository
public interface StockRepository extends JpaRepository<Stock, Long> {

    /**
     * Find a stock record by month
     *
     * Spring Data automatically generates the query based on method name.
     * Equivalent to: SELECT * FROM stocks WHERE month = ?
     *
     * @param monthName the month identifier (e.g., "Jan-2024")
     * @return Optional containing stock if found, empty otherwise
     */
    Optional<Stock> findByMonthName(String monthName);

    /**
     * Find all stocks for a specific company
     *
     * Spring Data automatically generates the query based on method name.
     * Equivalent to: SELECT * FROM stocks WHERE company_id = ?
     *
     * @param companyId the company ID
     * @return List of stocks for the company, empty list if none found
     */
    List<Stock> findAllByCompanyId(Long companyId);

    /**
     * Delete a stock record by month
     *
     * Spring Data automatically generates the query based on method name.
     * Equivalent to: DELETE FROM stocks WHERE month = ?
     *
     * @param monthName the month identifier (e.g., "Jan-2024")
     * @return number of records deleted
     */
    long deleteByMonthName(String monthName);

    /**
     * Custom query to find all stocks for a company ordered by month
     *
     * Uses @Query annotation for explicit JPQL query.
     * Useful for more complex queries than method naming conventions support.
     *
     * @param companyId the company ID
     * @return List of stocks ordered by month
     */
    @Query("SELECT s FROM Stock s WHERE s.company.id = :companyId ORDER BY s.monthName")
    List<Stock> findStocksByCompanyIdOrderByMonthName(@Param("companyId") Long companyId);

    /**
     * Custom query to check if a stock exists for a given month
     *
     * More efficient than findByMonth when you only need to check existence.
     *
     * @param monthName the month identifier
     * @return true if stock exists, false otherwise
     */
    @Query("SELECT CASE WHEN COUNT(s) > 0 THEN true ELSE false END FROM Stock s WHERE s.monthName = :monthName")
    boolean existsByMonthName(@Param("monthName") String monthName);

    /**
     * Custom query to get stocks within a price range
     *
     * @param minPrice minimum closing price
     * @param maxPrice maximum closing price
     * @return List of stocks within the price range
     */
    @Query("SELECT s FROM Stock s WHERE s.close >= :minPrice AND s.close <= :maxPrice ORDER BY s.close DESC")
    List<Stock> findStocksInPriceRange(@Param("minPrice") java.math.BigDecimal minPrice,
                                      @Param("maxPrice") java.math.BigDecimal maxPrice);

}
