package com.empower.stock.service;

import com.empower.stock.entity.Company;
import com.empower.stock.repository.CompanyRepository;
import com.empower.stock.exception.CompanyNotFoundException;
import com.empower.stock.exception.DuplicateCompanyException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Company Service
 *
 * Service layer for Company entity.
 * Provides business logic and operations for managing companies.
 */
@Service
@Transactional
@Slf4j
public class CompanyService {

    @Autowired
    private CompanyRepository companyRepository;

    /**
     * Get company information
     *
     * Retrieves the MRF company.
     *
     * @return Company object
     * @throws CompanyNotFoundException if not found
     */
    public Company getCompany() {
        log.info("Fetching company information");

        Company company = companyRepository.findBySymbol("MRF");

        if (company == null) {
            log.error("Company MRF not found");
            throw new CompanyNotFoundException("Company MRF not found in database");
        }

        log.info("Successfully retrieved company: {}", company.getName());
        return company;
    }

    /**
     * Get company by symbol
     *
     * @param symbol stock symbol
     * @return Company
     * @throws CompanyNotFoundException if not found
     */
    public Company getCompanyBySymbol(String symbol) {
        log.info("Fetching company with symbol: {}", symbol);

        Company company = companyRepository.findBySymbol(symbol);

        if (company == null) {
            log.error("Company with symbol {} not found", symbol);
            throw new CompanyNotFoundException("Company with symbol " + symbol + " not found");
        }

        return company;
    }

    /**
     * Get company by ID
     *
     * @param id company ID
     * @return Company
     * @throws CompanyNotFoundException if not found
     */
    public Company getCompanyById(Long id) {
        log.info("Fetching company with ID: {}", id);

        return companyRepository.findById(id)
            .orElseThrow(() -> {
                log.error("Company with ID {} not found", id);
                return new CompanyNotFoundException("Company with ID " + id + " not found");
            });
    }

    /**
     * Create new company
     *
     * @param company the company to create
     * @return created company
     * @throws DuplicateCompanyException if symbol exists
     */
    public Company createCompany(Company company) {
        log.info("Creating new company: {}", company.getName());

        Company existing = companyRepository.findBySymbol(company.getSymbol());
        if (existing != null) {
            log.warn("Company with symbol {} already exists", company.getSymbol());
            throw new DuplicateCompanyException("Company with symbol " + company.getSymbol() + " already exists");
        }

        Company saved = companyRepository.save(company);
        log.info("Company created successfully with ID: {}", saved.getId());

        return saved;
    }
}

