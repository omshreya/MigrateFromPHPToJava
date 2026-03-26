package com.empower.stock.repository;

import com.empower.stock.entity.Company;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Company Repository
 *
 * Spring Data JPA repository for Company entity.
 * Provides CRUD operations and custom query methods for company management.
 *
 * JpaRepository provides:
 * - save(Company) - Create or update
 * - findById(Long) - Find by primary key
 * - findAll() - Get all companies
 * - delete(Company) - Delete company
 * - deleteById(Long) - Delete by ID
 */
@Repository
public interface CompanyRepository extends JpaRepository<Company, Long> {

    /**
     * Find a company by its stock symbol
     *
     * @param symbol the stock symbol (e.g., "MRF")
     * @return Company if found, null otherwise
     */
    Company findBySymbol(String symbol);

}
