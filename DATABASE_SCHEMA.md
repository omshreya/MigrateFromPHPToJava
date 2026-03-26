# Database Schema Documentation

## Overview

This document describes the H2 database schema for the Stock Management System. The database uses a relational model with two main tables: `companies` and `stocks`.

## Database Diagram

```
┌─────────────────────────────┐
│       COMPANIES             │
├─────────────────────────────┤
│ id (PK)                     │
│ name (NOT NULL)             │
│ symbol (UNIQUE, NOT NULL)   │
│ industry                    │
│ exchange                    │
│ founded_year                │
│ headquarters                │
│ website                     │
└─────────────────────────────┘
          ▲ 1
          │
          │ (1:M)
          │
          │ M
          ▼
┌─────────────────────────────┐
│         STOCKS              │
├─────────────────────────────┤
│ id (PK)                     │
│ month (UNIQUE, NOT NULL)    │
│ open                        │
│ high                        │
│ low                         │
│ close                       │
│ volume                      │
│ company_id (FK)             │
└─────────────────────────────┘
```

## Table Specifications

### 1. COMPANIES Table

Stores information about companies whose stocks are managed by the system.

#### Columns

| Column | Type | Constraints | Description |
|--------|------|-------------|-------------|
| `id` | BIGINT | PRIMARY KEY, AUTO_INCREMENT | Unique identifier for the company |
| `name` | VARCHAR(255) | NOT NULL | Company name (e.g., "MRF Ltd") |
| `symbol` | VARCHAR(20) | NOT NULL, UNIQUE | Stock ticker symbol (e.g., "MRF") |
| `industry` | VARCHAR(255) | - | Industry sector (e.g., "Tyres and Rubber") |
| `exchange` | VARCHAR(50) | - | Stock exchange code (e.g., "NSE") |
| `founded_year` | INT | - | Year the company was founded |
| `headquarters` | VARCHAR(255) | - | Company headquarters location |
| `website` | VARCHAR(255) | - | Company website URL |
| `created_at` | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP | Record creation timestamp |
| `updated_at` | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP | Record last update timestamp |

#### Indexes

| Index Name | Columns | Type | Purpose |
|------------|---------|------|---------|
| PRIMARY | `id` | UNIQUE | Primary key |
| `idx_company_symbol` | `symbol` | NORMAL | Fast lookup by symbol |
| `idx_company_name` | `name` | NORMAL | Fast lookup by company name |

#### Example Data

```sql
INSERT INTO companies VALUES (
    1,
    'MRF Ltd',
    'MRF',
    'Tyres and Rubber',
    'NSE',
    1946,
    'Chennai, India',
    'https://www.mrftyres.com'
);
```

---

### 2. STOCKS Table

Stores monthly stock price data for companies.

#### Columns

| Column | Type | Constraints | Description |
|--------|------|-------------|-------------|
| `id` | BIGINT | PRIMARY KEY, AUTO_INCREMENT | Unique identifier for the stock record |
| `month` | VARCHAR(20) | NOT NULL, UNIQUE | Month identifier (e.g., "Jan-2024") |
| `open` | DECIMAL(19,2) | - | Opening price for the month |
| `high` | DECIMAL(19,2) | - | Highest price during the month |
| `low` | DECIMAL(19,2) | - | Lowest price during the month |
| `close` | DECIMAL(19,2) | - | Closing price for the month |
| `volume` | BIGINT | - | Trading volume for the month |
| `company_id` | BIGINT | NOT NULL, FK | Foreign key reference to companies table |
| `created_at` | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP | Record creation timestamp |
| `updated_at` | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP | Record last update timestamp |

#### Constraints

| Constraint | Type | Details |
|------------|------|---------|
| `PK_stocks` | PRIMARY KEY | `id` |
| `fk_stock_company` | FOREIGN KEY | `company_id` → `companies.id` ON DELETE CASCADE |
| `uk_stock_month` | UNIQUE | `month` |

#### Indexes

| Index Name | Columns | Type | Purpose |
|------------|---------|------|---------|
| PRIMARY | `id` | UNIQUE | Primary key |
| `idx_stock_month` | `month` | UNIQUE | Fast lookup by month, prevents duplicates |
| `idx_stock_company_id` | `company_id` | NORMAL | Fast lookup by company |
| `idx_stock_company_month` | `company_id, month` | COMPOSITE | Optimize queries filtering by both company and month |
| `idx_stock_open_high_low_close` | `open, high, low, close` | COMPOSITE | Optimize price range queries |

#### Example Data

```sql
INSERT INTO stocks (month, open, high, low, close, volume, company_id) VALUES
('Jan-2024', 10000.00, 1000.00, 10000.00, 10000.00, 10000, 1),
('Feb-2024', 133500.00, 138000.00, 132500.00, 137200.00, 1100, 1),
('Mar-2024', 137200.00, 139500.00, 136000.00, 138000.00, 1500, 1);
```

---

## Relationships

### One-to-Many (1:M) Relationship

- **Parent**: `companies` (1 side)
- **Child**: `stocks` (M side)
- **Foreign Key**: `stocks.company_id` → `companies.id`
- **Cascade Behavior**: ON DELETE CASCADE
  - When a company is deleted, all associated stocks are automatically deleted
- **Orphan Removal**: Enabled
  - When a stock is removed from a company's stock list, it's deleted from the database

### Referential Integrity

The foreign key constraint `fk_stock_company` ensures:
- You cannot insert a stock record with a non-existent company_id
- You cannot update a stock's company_id to a non-existent company
- Deleting a company automatically deletes all its stocks

---

## Indexes and Performance

### Why These Indexes?

1. **`idx_stock_month` (UNIQUE)**
   - Enforces uniqueness of month values
   - Enables fast direct lookup by month
   - Supports queries: `SELECT * FROM stocks WHERE month = ?`

2. **`idx_stock_company_id`**
   - Enables fast lookup of all stocks for a company
   - Supports queries: `SELECT * FROM stocks WHERE company_id = ?`

3. **`idx_stock_company_month` (COMPOSITE)**
   - Optimizes queries filtering by both company and month
   - Supports queries: `SELECT * FROM stocks WHERE company_id = ? AND month = ?`

4. **`idx_company_symbol`**
   - Supports fast company lookup by stock symbol
   - Useful for initial data load: `SELECT * FROM companies WHERE symbol = 'MRF'`

### Query Performance Examples

#### Fast Queries (using indexes)

```sql
-- Uses idx_stock_month
SELECT * FROM stocks WHERE month = 'Jan-2024';

-- Uses idx_stock_company_id
SELECT * FROM stocks WHERE company_id = 1;

-- Uses idx_stock_company_month
SELECT * FROM stocks WHERE company_id = 1 AND month = 'Jan-2024';

-- Uses idx_company_symbol
SELECT * FROM companies WHERE symbol = 'MRF';
```

#### Full Table Scans (no indexes, slower)

```sql
-- No index on volume
SELECT * FROM stocks WHERE volume > 1000;

-- No index on price columns
SELECT * FROM stocks WHERE open > 130000 AND close < 140000;
```

---

## JPA Entity Mapping

### Company Entity

```java
@Entity
@Table(name = "companies")
public class Company {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, unique = true)
    private String symbol;
    
    @OneToMany(mappedBy = "company", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Stock> stocks;
}
```

### Stock Entity

```java
@Entity
@Table(name = "stocks", indexes = {
    @Index(name = "idx_stock_month", columnList = "month", unique = true),
    @Index(name = "idx_stock_company_id", columnList = "company_id"),
    @Index(name = "idx_stock_company_month", columnList = "company_id,month")
})
public class Stock {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(unique = true, nullable = false)
    private String month;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "company_id", nullable = false)
    private Company company;
}
```

---

## Data Types and Precision

### Numeric Fields (Stock Prices)

- **Type**: `DECIMAL(19, 2)`
- **Total Digits**: 19 (precision)
- **Decimal Places**: 2 (scale)
- **Range**: -9,223,372,036,854,775,808.00 to 9,223,372,036,854,775,807.00
- **Example**: 133500.00, 137200.25
- **Recommendation**: Use `java.math.BigDecimal` for accurate financial calculations

### Volume

- **Type**: `BIGINT`
- **Range**: -9,223,372,036,854,775,808 to 9,223,372,036,854,775,807
- **Used for**: Trading volumes (number of shares traded)

---

## Constraints and Validations

### Database Level

1. **NOT NULL Constraints**
   - Company: `name`, `symbol`
   - Stock: `month`, `company_id`

2. **UNIQUE Constraints**
   - Company: `symbol` (only one company per symbol)
   - Stock: `month` (only one stock record per month)

3. **Foreign Key Constraints**
   - Stock.company_id must reference existing Company.id
   - ON DELETE CASCADE for referential integrity

### Application Level (Java Annotations)

```java
@NotNull
@NotBlank
private String name;

@Min(value = 1900)
@Max(value = 2100)
private Integer foundedYear;

@DecimalMin(value = "0.0", inclusive = false)
private BigDecimal open;
```

---

## Migration from JSON

### Data Transformation

**Before (JSON)**
```json
{
  "company": {
    "name": "MRF Ltd",
    "symbol": "MRF",
    "stocks": [
      {
        "month": "Jan-2024",
        "open": 10000,
        "high": 1000
      }
    ]
  }
}
```

**After (Database)**

Companies Table:
| id | name | symbol | ... |
|---|---|---|---|
| 1 | MRF Ltd | MRF | ... |

Stocks Table:
| id | month | open | high | company_id |
|---|---|---|---|---|
| 1 | Jan-2024 | 10000.00 | 1000.00 | 1 |

---

## Maintenance and Administration

### Common Admin Queries

```sql
-- Get company with all stocks
SELECT c.*, s.* FROM companies c 
LEFT JOIN stocks s ON c.id = s.company_id 
WHERE c.symbol = 'MRF';

-- Count stocks per company
SELECT c.name, COUNT(s.id) as stock_count 
FROM companies c 
LEFT JOIN stocks s ON c.id = s.company_id 
GROUP BY c.id;

-- Find duplicate months (should be none due to UNIQUE constraint)
SELECT month, COUNT(*) as count FROM stocks GROUP BY month HAVING COUNT(*) > 1;

-- Get statistics for a company
SELECT 
  c.name,
  MIN(s.low) as min_price,
  MAX(s.high) as max_price,
  AVG((s.open + s.close) / 2) as avg_price,
  SUM(s.volume) as total_volume
FROM companies c
JOIN stocks s ON c.id = s.company_id
GROUP BY c.id;
```

### Backup Considerations

- H2 database files are located in `./data/stockdb.h2.db`
- Regular backups recommended for production
- Use H2 console to export/import data: `SCRIPT TO 'backup.sql'`

---

## Configuration Properties

```properties
# H2 Database
spring.datasource.url=jdbc:h2:file:./data/stockdb;MODE=MySQL;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE
spring.datasource.driverClassName=org.h2.Driver
spring.jpa.hibernate.ddl-auto=update
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.H2Dialect

# H2 Console
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console
```

---

## Troubleshooting

### Issue: Unique constraint violation on month

**Cause**: Attempting to insert duplicate month values

**Solution**:
```sql
-- Check for duplicates
SELECT month, COUNT(*) FROM stocks GROUP BY month HAVING COUNT(*) > 1;

-- Delete duplicates and keep one
DELETE FROM stocks WHERE id NOT IN (
  SELECT MIN(id) FROM stocks GROUP BY month
);
```

### Issue: Foreign key constraint violation

**Cause**: Attempting to insert stock with non-existent company_id

**Solution**:
```sql
-- Verify company exists
SELECT * FROM companies WHERE id = ?;

-- Insert company first if missing
INSERT INTO companies (name, symbol) VALUES ('Company Name', 'SYMBOL');
```

### Issue: Schema not being created

**Cause**: `spring.jpa.hibernate.ddl-auto` set to `validate` without existing schema

**Solution**:
- Set `ddl-auto=update` or `ddl-auto=create` during first run
- Or run `schema.sql` manually

---

## See Also

- [JPA Entity Documentation](./src/main/java/com/empower/stock/entity/)
- [DTO Documentation](./src/main/java/com/empower/stock/dto/)
- [Application Properties](./src/main/resources/application.properties)
