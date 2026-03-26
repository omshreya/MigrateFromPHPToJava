package com.empower.stock.mapper;

import com.empower.stock.dto.CompanyDTO;
import com.empower.stock.dto.StockDTO;
import com.empower.stock.entity.Company;
import com.empower.stock.entity.Stock;
import org.springframework.stereotype.Component;

/**
 * Mapper Component for converting between Entity and DTO objects.
 *
 * Provides utility methods to convert Company and Stock entities
 * to their corresponding DTOs and vice versa.
 */
@Component
public class EntityMapper {

    /**
     * Convert Company entity to CompanyDTO
     *
     * @param company the Company entity
     * @return CompanyDTO
     */
    public CompanyDTO toCompanyDTO(Company company) {
        if (company == null) {
            return null;
        }

        return CompanyDTO.builder()
                .id(company.getId())
                .name(company.getName())
                .symbol(company.getSymbol())
                .industry(company.getIndustry())
                .exchange(company.getExchange())
                .foundedYear(company.getFoundedYear())
                .headquarters(company.getHeadquarters())
                .website(company.getWebsite())
                .build();
    }

    /**
     * Convert CompanyDTO to Company entity
     *
     * @param companyDTO the CompanyDTO
     * @return Company entity
     */
    public Company toCompanyEntity(CompanyDTO companyDTO) {
        if (companyDTO == null) {
            return null;
        }

        return Company.builder()
                .id(companyDTO.getId())
                .name(companyDTO.getName())
                .symbol(companyDTO.getSymbol())
                .industry(companyDTO.getIndustry())
                .exchange(companyDTO.getExchange())
                .foundedYear(companyDTO.getFoundedYear())
                .headquarters(companyDTO.getHeadquarters())
                .website(companyDTO.getWebsite())
                .build();
    }

    /**
     * Convert Stock entity to StockDTO
     *
     * @param stock the Stock entity
     * @return StockDTO
     */
    public StockDTO toStockDTO(Stock stock) {
        if (stock == null) {
            return null;
        }

        return StockDTO.builder()
                .id(stock.getId())
                .monthName(stock.getMonthName())
                .open(stock.getOpen())
                .high(stock.getHigh())
                .low(stock.getLow())
                .close(stock.getClose())
                .volume(stock.getVolume())
                .build();
    }

    /**
     * Convert StockDTO to Stock entity
     *
     * @param stockDTO the StockDTO
     * @return Stock entity
     */
    public Stock toStockEntity(StockDTO stockDTO) {
        if (stockDTO == null) {
            return null;
        }

        return Stock.builder()
                .id(stockDTO.getId())
                .monthName(stockDTO.getMonthName())
                .open(convertNumberToBigDecimal(stockDTO.getOpen()))
                .high(convertNumberToBigDecimal(stockDTO.getHigh()))
                .low(convertNumberToBigDecimal(stockDTO.getLow()))
                .close(convertNumberToBigDecimal(stockDTO.getClose()))
                .volume(stockDTO.getVolume())
                .build();
    }

    /**
     * Convert Number to BigDecimal
     * Handles null, Integer, Long, Double, and BigDecimal types
     *
     * @param number the Number to convert
     * @return BigDecimal or null if input is null
     */
    private java.math.BigDecimal convertNumberToBigDecimal(Number number) {
        if (number == null) {
            return null;
        }

        if (number instanceof java.math.BigDecimal) {
            return (java.math.BigDecimal) number;
        } else if (number instanceof Double) {
            return java.math.BigDecimal.valueOf((Double) number);
        } else if (number instanceof Long) {
            return java.math.BigDecimal.valueOf((Long) number);
        } else if (number instanceof Integer) {
            return java.math.BigDecimal.valueOf(((Integer) number).longValue());
        } else {
            return java.math.BigDecimal.valueOf(number.doubleValue());
        }
    }
}
