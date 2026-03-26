package com.empower.stock.service;

import com.empower.stock.entity.Company;
import com.empower.stock.entity.Stock;
import com.empower.stock.repository.CompanyRepository;
import com.empower.stock.repository.StockRepository;
import com.empower.stock.exception.StockNotFoundException;
import com.empower.stock.exception.CompanyNotFoundException;
import com.empower.stock.exception.DuplicateStockException;
import com.empower.stock.exception.InvalidStockException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.List;

/**
 * Stock Service
 *
 * Service layer for Stock entity.
 * Provides business logic and CRUD operations for managing stocks.
 */
@Service
@Transactional
@Slf4j
public class StockService {

    @Autowired
    private StockRepository stockRepository;

    @Autowired
    private CompanyRepository companyRepository;

    /**
     * Get all stocks
     *
     * @return List of all stocks
     */
    public List<Stock> getAllStocks() {
        log.info("Fetching all stocks");
        List<Stock> stocks = stockRepository.findAll();
        log.info("Retrieved {} stocks", stocks.size());
        return stocks;
    }

    /**
     * Get stock by month
     *
     * @param month month identifier
     * @return Stock
     * @throws StockNotFoundException if not found
     */
    public Stock getStockByMonth(String month) {
        log.info("Fetching stock for month: {}", month);

        if (month == null || month.trim().isEmpty()) {
            log.error("Month cannot be null or empty");
            throw new InvalidStockException("Month cannot be null or empty");
        }

        Stock stock = stockRepository.findByMonthName(month)
            .orElseThrow(() -> {
                log.error("Stock not found for month: {}", month);
                return new StockNotFoundException("Stock not found for month: " + month);
            });

        log.info("Successfully retrieved stock for month: {}", month);
        return stock;
    }

    /**
     * Get all stocks for a company
     *
     * @param companyId company ID
     * @return List of stocks
     * @throws CompanyNotFoundException if company not found
     */
    public List<Stock> getCompanyStocks(Long companyId) {
        log.info("Fetching stocks for company ID: {}", companyId);

        companyRepository.findById(companyId)
            .orElseThrow(() -> {
                log.error("Company with ID {} not found", companyId);
                return new CompanyNotFoundException("Company not found");
            });

        List<Stock> stocks = stockRepository.findStocksByCompanyIdOrderByMonthName(companyId);
        log.info("Retrieved {} stocks for company ID: {}", stocks.size(), companyId);
        return stocks;
    }

    /**
     * Create new stock record with validation
     *
     * Validates:
     * - Month unique and not empty
     * - All prices positive and within range
     * - Price relationships (low <= open <= high)
     * - Volume non-negative
     * - Company exists
     *
     * @param stock the stock to create
     * @return created stock
     * @throws InvalidStockException if validation fails
     * @throws DuplicateStockException if month exists
     */
    public Stock createStock(Stock stock) {
        log.info("Creating new stock for month: {}", stock.getMonthName());

        validateStock(stock);

        if (stockRepository.existsByMonthName(stock.getMonthName())) {
            log.warn("Stock already exists for month: {}", stock.getMonthName());
            throw new DuplicateStockException("Stock already exists for month: " + stock.getMonthName());
        }

        if (stock.getCompany() == null || stock.getCompany().getId() == null) {
            log.error("Company not specified for stock");
            throw new InvalidStockException("Company must be specified");
        }

        companyRepository.findById(stock.getCompany().getId())
            .orElseThrow(() -> {
                log.error("Company with ID {} not found", stock.getCompany().getId());
                return new CompanyNotFoundException("Company not found");
            });

        normalizeNumericFields(stock);

        Stock saved = stockRepository.save(stock);
        log.info("Stock created successfully for month: {} with ID: {}", stock.getMonthName(), saved.getId());

        return saved;
    }

    /**
     * Update existing stock record
     *
     * Supports partial updates. Validates only provided fields.
     *
     * @param month month identifier
     * @param updates updated stock data
     * @return updated stock
     * @throws StockNotFoundException if not found
     */
    public Stock updateStock(String month, Stock updates) {
        log.info("Updating stock for month: {}", month);

        if (month == null || month.trim().isEmpty()) {
            log.error("Month cannot be null or empty");
            throw new InvalidStockException("Month cannot be null or empty");
        }

        Stock existing = stockRepository.findByMonthName(month)
            .orElseThrow(() -> {
                log.error("Stock not found for month: {}", month);
                return new StockNotFoundException("Stock not found for month: " + month);
            });

        // Update only provided fields
        if (updates.getOpen() != null) {
            validatePrice("open", updates.getOpen());
            existing.setOpen(updates.getOpen());
        }
        if (updates.getHigh() != null) {
            validatePrice("high", updates.getHigh());
            existing.setHigh(updates.getHigh());
        }
        if (updates.getLow() != null) {
            validatePrice("low", updates.getLow());
            existing.setLow(updates.getLow());
        }
        if (updates.getClose() != null) {
            validatePrice("close", updates.getClose());
            existing.setClose(updates.getClose());
        }
        if (updates.getVolume() != null) {
            validateVolume(updates.getVolume());
            existing.setVolume(updates.getVolume());
        }

        validatePriceRelationships(existing);
        normalizeNumericFields(existing);

        Stock saved = stockRepository.save(existing);
        log.info("Stock updated successfully for month: {}", month);

        return saved;
    }

    /**
     * Delete stock record
     *
     * @param month month identifier
     * @throws StockNotFoundException if not found
     */
    public void deleteStock(String month) {
        log.info("Deleting stock for month: {}", month);

        if (month == null || month.trim().isEmpty()) {
            log.error("Month cannot be null or empty");
            throw new InvalidStockException("Month cannot be null or empty");
        }

        if (!stockRepository.existsByMonthName(month)) {
            log.error("Stock not found for month: {}", month);
            throw new StockNotFoundException("Stock not found for month: " + month);
        }

        long deleted = stockRepository.deleteByMonthName(month);
        log.info("Stock deleted successfully for month: {}. Deleted count: {}", month, deleted);
    }

    // === PRIVATE VALIDATION METHODS ===

    /**
     * Validate entire stock record
     */
    private void validateStock(Stock stock) {
        log.debug("Validating stock: {}", stock);

        if (stock.getMonthName() == null || stock.getMonthName().trim().isEmpty()) {
            throw new InvalidStockException("Month cannot be null or empty");
        }

        if (stock.getOpen() != null) validatePrice("open", stock.getOpen());
        if (stock.getHigh() != null) validatePrice("high", stock.getHigh());
        if (stock.getLow() != null) validatePrice("low", stock.getLow());
        if (stock.getClose() != null) validatePrice("close", stock.getClose());
        if (stock.getVolume() != null) validateVolume(stock.getVolume());

        validatePriceRelationships(stock);
    }

    /**
     * Validate single price field
     */
    private void validatePrice(String fieldName, BigDecimal price) {
        if (price == null) return;

        if (price.compareTo(BigDecimal.ZERO) <= 0) {
            log.error("{} price must be greater than 0, got: {}", fieldName, price);
            throw new InvalidStockException(fieldName + " price must be greater than 0");
        }

        if (price.compareTo(new BigDecimal("999999999.99")) > 0) {
            log.error("{} price exceeds maximum: {}", fieldName, price);
            throw new InvalidStockException(fieldName + " price exceeds maximum allowed");
        }
    }

    /**
     * Validate volume field
     */
    private void validateVolume(Long volume) {
        if (volume == null) return;

        if (volume < 0) {
            log.error("Volume cannot be negative: {}", volume);
            throw new InvalidStockException("Volume cannot be negative");
        }
    }

    /**
     * Validate price relationships (low <= open <= high)
     */
    private void validatePriceRelationships(Stock stock) {
        if (stock.getLow() == null || stock.getOpen() == null ||
            stock.getHigh() == null) {
            return;
        }

        if (stock.getLow().compareTo(stock.getOpen()) > 0) {
            log.error("Low price {} > Open price {}", stock.getLow(), stock.getOpen());
            throw new InvalidStockException("Low price cannot be greater than Open price");
        }

        if (stock.getOpen().compareTo(stock.getHigh()) > 0) {
            log.error("Open price {} > High price {}", stock.getOpen(), stock.getHigh());
            throw new InvalidStockException("Open price cannot be greater than High price");
        }

        if (stock.getLow().compareTo(stock.getHigh()) > 0) {
            log.error("Low price {} > High price {}", stock.getLow(), stock.getHigh());
            throw new InvalidStockException("Low price cannot be greater than High price");
        }
    }

    /**
     * Normalize numeric fields to 2 decimal places
     */
    private void normalizeNumericFields(Stock stock) {
        if (stock.getOpen() != null) {
            stock.setOpen(stock.getOpen().setScale(2, java.math.RoundingMode.HALF_UP));
        }
        if (stock.getHigh() != null) {
            stock.setHigh(stock.getHigh().setScale(2, java.math.RoundingMode.HALF_UP));
        }
        if (stock.getLow() != null) {
            stock.setLow(stock.getLow().setScale(2, java.math.RoundingMode.HALF_UP));
        }
        if (stock.getClose() != null) {
            stock.setClose(stock.getClose().setScale(2, java.math.RoundingMode.HALF_UP));
        }
    }
}
