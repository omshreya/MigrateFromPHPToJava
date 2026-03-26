package com.empower.stock.controller;

import com.empower.stock.entity.Stock;
import com.empower.stock.service.StockService;
import com.empower.stock.exception.StockNotFoundException;
import com.empower.stock.exception.DuplicateStockException;
import com.empower.stock.exception.InvalidStockException;
import com.empower.stock.exception.CompanyNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

/**
 * Stock REST Controller
 *
 * Handles all HTTP requests related to stock operations.
 * Provides endpoints for CRUD operations on stock records.
 */
@RestController
@RequestMapping("/api/stocks")
@CrossOrigin(origins = "*", maxAge = 3600)
@Slf4j
public class StockController {

    @Autowired
    private StockService stockService;

    /**
     * Get all stocks
     * Endpoint: GET /api/stocks
     * HTTP Status: 200 OK
     */
    @GetMapping
    public ResponseEntity<?> getAllStocks() {
        log.info("GET /api/stocks - Retrieving all stocks");

        try {
            List<Stock> stocks = stockService.getAllStocks();
            log.info("Retrieved {} stocks successfully", stocks.size());
            return ResponseEntity.ok(stocks);
        } catch (Exception e) {
            log.error("Error retrieving all stocks", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ErrorResponse(500, "Internal Server Error", "Failed to retrieve stocks"));
        }
    }

    /**
     * Get stock by month
     * Endpoint: GET /api/stocks/{month}
     * HTTP Status: 200 OK, 404 Not Found
     */
    @GetMapping("/{month}")
    public ResponseEntity<?> getStockByMonth(@PathVariable String month) {
        log.info("GET /api/stocks/{} - Retrieving stock by month", month);

        try {
            Stock stock = stockService.getStockByMonth(month);
            log.info("Stock retrieved successfully for month: {}", month);
            return ResponseEntity.ok(stock);
        } catch (StockNotFoundException e) {
            log.warn("Stock not found for month: {}", month);
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponse(404, "Not Found", e.getMessage()));
        } catch (InvalidStockException e) {
            log.warn("Invalid stock request: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ErrorResponse(400, "Bad Request", e.getMessage()));
        } catch (Exception e) {
            log.error("Unexpected error retrieving stock", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ErrorResponse(500, "Internal Server Error", "An unexpected error occurred"));
        }
    }

    /**
     * Create new stock
     * Endpoint: POST /api/stocks
     * HTTP Status: 201 Created, 400/404/409 Error
     */
    @PostMapping
    public ResponseEntity<?> createStock(@Valid @RequestBody Stock stock) {
        log.info("POST /api/stocks - Creating new stock for month: {}", stock.getMonthName());

        try {
            Stock created = stockService.createStock(stock);
            log.info("Stock created successfully with ID: {}", created.getId());
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (InvalidStockException e) {
            log.warn("Invalid stock data: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ErrorResponse(400, "Bad Request", e.getMessage()));
        } catch (DuplicateStockException e) {
            log.warn("Duplicate stock attempt: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(new ErrorResponse(409, "Conflict", e.getMessage()));
        } catch (CompanyNotFoundException e) {
            log.warn("Company not found: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponse(404, "Not Found", e.getMessage()));
        } catch (Exception e) {
            log.error("Unexpected error creating stock", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ErrorResponse(500, "Internal Server Error", "Failed to create stock"));
        }
    }

    /**
     * Update stock
     * Endpoint: PUT /api/stocks/{month}
     * HTTP Status: 200 OK, 400/404 Error
     */
    @PutMapping("/{month}")
    public ResponseEntity<?> updateStock(
            @PathVariable String month,
            @Valid @RequestBody Stock updates) {
        log.info("PUT /api/stocks/{} - Updating stock", month);

        try {
            Stock updated = stockService.updateStock(month, updates);
            log.info("Stock updated successfully for month: {}", month);
            return ResponseEntity.ok(updated);
        } catch (StockNotFoundException e) {
            log.warn("Stock not found for update: {}", month);
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponse(404, "Not Found", e.getMessage()));
        } catch (InvalidStockException e) {
            log.warn("Invalid stock data for update: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ErrorResponse(400, "Bad Request", e.getMessage()));
        } catch (Exception e) {
            log.error("Unexpected error updating stock", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ErrorResponse(500, "Internal Server Error", "Failed to update stock"));
        }
    }

    /**
     * Delete stock
     * Endpoint: DELETE /api/stocks/{monthName}
     * HTTP Status: 204 No Content, 404 Error
     */
    @DeleteMapping("/{monthName}")
    public ResponseEntity<?> deleteStock(@PathVariable String monthName) {
        log.info("DELETE /api/stocks/{} - Deleting stock", monthName);

        try {
            stockService.deleteStock(monthName);
            log.info("Stock deleted successfully for monthName: {}", monthName);
            return ResponseEntity.noContent().build();
        } catch (StockNotFoundException e) {
            log.warn("Stock not found for deletion: {}", monthName);
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponse(404, "Not Found", e.getMessage()));
        } catch (InvalidStockException e) {
            log.warn("Invalid delete request: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ErrorResponse(400, "Bad Request", e.getMessage()));
        } catch (Exception e) {
            log.error("Unexpected error deleting stock", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ErrorResponse(500, "Internal Server Error", "Failed to delete stock"));
        }
    }

    /**
     * Get stocks by company
     * Endpoint: GET /api/stocks/company/{companyId}
     * HTTP Status: 200 OK, 404 Not Found
     */
    @GetMapping("/company/{companyId}")
    public ResponseEntity<?> getCompanyStocks(@PathVariable Long companyId) {
        log.info("GET /api/stocks/company/{} - Retrieving stocks for company", companyId);

        try {
            List<Stock> stocks = stockService.getCompanyStocks(companyId);
            log.info("Retrieved {} stocks for company ID: {}", stocks.size(), companyId);
            return ResponseEntity.ok(stocks);
        } catch (CompanyNotFoundException e) {
            log.warn("Company not found: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponse(404, "Not Found", e.getMessage()));
        } catch (Exception e) {
            log.error("Unexpected error retrieving company stocks", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ErrorResponse(500, "Internal Server Error", "Failed to retrieve stocks"));
        }
    }
}
