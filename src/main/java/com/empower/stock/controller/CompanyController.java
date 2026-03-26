package com.empower.stock.controller;

import com.empower.stock.entity.Company;
import com.empower.stock.service.CompanyService;
import com.empower.stock.exception.CompanyNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Company REST Controller
 *
 * Handles all HTTP requests related to company operations.
 * Provides endpoints for retrieving company information.
 */
@RestController
@RequestMapping("/api/company")
@CrossOrigin(origins = "*", maxAge = 3600)
@Slf4j
public class CompanyController {

    @Autowired
    private CompanyService companyService;

    /**
     * Get company information
     *
     * Endpoint: GET /api/company
     * HTTP Status: 200 OK
     *
     * @return ResponseEntity with Company object
     */
    @GetMapping
    public ResponseEntity<?> getCompany() {
        log.info("GET /api/company - Retrieving company information");

        try {
            Company company = companyService.getCompany();
            log.info("Company retrieved successfully: {}", company.getName());
            return ResponseEntity.ok(company);
        } catch (CompanyNotFoundException e) {
            log.error("Company not found: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponse(404, "Not Found", e.getMessage()));
        } catch (Exception e) {
            log.error("Unexpected error retrieving company", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ErrorResponse(500, "Internal Server Error", "An unexpected error occurred"));
        }
    }

    /**
     * Get company by symbol
     *
     * Endpoint: GET /api/company/{symbol}
     * @param symbol the stock symbol
     * @return ResponseEntity with Company object
     */
    /*@GetMapping("/{symbol}")
    public ResponseEntity<?> getCompanyBySymbol(@PathVariable String symbol) {
        log.info("GET /api/company/{} - Retrieving company by symbol", symbol);

        try {
            Company company = companyService.getCompanyBySymbol(symbol);
            log.info("Company retrieved successfully: {}", company.getName());
            return ResponseEntity.ok(company);
        } catch (CompanyNotFoundException e) {
            log.error("Company not found for symbol: {}", symbol);
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponse(404, "Not Found", e.getMessage()));
        } catch (Exception e) {
            log.error("Unexpected error retrieving company", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ErrorResponse(500, "Internal Server Error", "An unexpected error occurred"));
        }
    }*/

    /**
     * Get company by ID
     *
     * Endpoint: GET /api/company/id/{id}
     * @param id the company ID
     * @return ResponseEntity with Company object
     */
    /*@GetMapping("/id/{id}")
    public ResponseEntity<?> getCompanyById(@PathVariable Long id) {
        log.info("GET /api/company/id/{} - Retrieving company by ID", id);

        try {
            Company company = companyService.getCompanyById(id);
            log.info("Company retrieved successfully: {}", company.getName());
            return ResponseEntity.ok(company);
        } catch (CompanyNotFoundException e) {
            log.error("Company not found for ID: {}", id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponse(404, "Not Found", e.getMessage()));
        } catch (Exception e) {
            log.error("Unexpected error retrieving company", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ErrorResponse(500, "Internal Server Error", "An unexpected error occurred"));
        }
    }*/
}
