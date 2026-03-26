-- ============================================================================
-- MRF Stock Database Schema
-- Generated for H2 Database
-- ============================================================================

-- ============================================================================
-- Companies Table
-- ============================================================================
CREATE TABLE IF NOT EXISTS companies (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(255) NOT NULL,
    symbol VARCHAR(20) NOT NULL UNIQUE,
    industry VARCHAR(255),
    exchange VARCHAR(50),
    founded_year INT,
    headquarters VARCHAR(255),
    website VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Create indexes on companies table
CREATE INDEX idx_company_symbol ON companies(symbol);
CREATE INDEX idx_company_name ON companies(name);

-- ============================================================================
-- Stocks Table
-- ============================================================================
CREATE TABLE IF NOT EXISTS stocks (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    month VARCHAR(20) NOT NULL UNIQUE,
    open DECIMAL(19, 2),
    high DECIMAL(19, 2),
    low DECIMAL(19, 2),
    close DECIMAL(19, 2),
    volume BIGINT,
    company_id BIGINT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT fk_stock_company FOREIGN KEY (company_id) REFERENCES companies(id) ON DELETE CASCADE
);

-- Create indexes on stocks table for efficient queries
CREATE INDEX idx_stock_month ON stocks(month);
CREATE INDEX idx_stock_company_id ON stocks(company_id);
CREATE INDEX idx_stock_company_month ON stocks(company_id, month);
CREATE INDEX idx_stock_open_high_low_close ON stocks(open, high, low, close);

-- ============================================================================
-- Constraints and Validations
-- ============================================================================
-- Month field must be unique to prevent duplicate entries
-- Company_id is a foreign key referencing companies table
-- ON DELETE CASCADE ensures stock records are deleted when company is deleted
