package com.empower.stock.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Objects;

/**
 * Stock Entity
 *
 * Represents stock data for a specific monthName.
 * Each stock record belongs to one company.
 */
@Entity
@Table(
        name = "stocks",
        indexes = {
                @Index(name = "idx_stock_month_name", columnList = "month_name", unique = true),
                @Index(name = "idx_stock_company_id", columnList = "company_id"),
                @Index(name = "idx_stock_company_month_name", columnList = "company_id,month_name")
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Stock {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull(message = "MonthName cannot be null")
    @NotBlank(message = "MonthName cannot be blank")
    @Column(name = "month_name", nullable = false, unique = true, length = 20)
    private String monthName;

    @DecimalMin(value = "0.0", inclusive = false, message = "Open price must be greater than 0")
    @DecimalMax(value = "999999999.99", message = "Open price cannot exceed 999999999.99")
    @Column(name = "open", precision = 19, scale = 2)
    private BigDecimal open;

    @DecimalMin(value = "0.0", inclusive = false, message = "High price must be greater than 0")
    @DecimalMax(value = "999999999.99", message = "High price cannot exceed 999999999.99")
    @Column(name = "high", precision = 19, scale = 2)
    private BigDecimal high;

    @DecimalMin(value = "0.0", inclusive = false, message = "Low price must be greater than 0")
    @DecimalMax(value = "999999999.99", message = "Low price cannot exceed 999999999.99")
    @Column(name = "low", precision = 19, scale = 2)
    private BigDecimal low;

    @DecimalMin(value = "0.0", inclusive = false, message = "Close price must be greater than 0")
    @DecimalMax(value = "999999999.99", message = "Close price cannot exceed 999999999.99")
    @Column(name = "close", precision = 19, scale = 2)
    private BigDecimal close;

    @Min(value = 0, message = "Volume cannot be negative")
    @Column(name = "volume")
    private Long volume;

    @NotNull(message = "Company cannot be null")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "company_id", nullable = false, foreignKey = @ForeignKey(name = "fk_stock_company"))
    @JsonBackReference
    private Company company;

    @Override
    public String toString() {
        return "Stock{" +
                "id=" + id +
                ", monthName='" + monthName + '\'' +
                ", open=" + open +
                ", high=" + high +
                ", low=" + low +
                ", close=" + close +
                ", volume=" + volume +
                ", companyId=" + (company != null ? company.getId() : null) +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Stock)) return false;
        Stock stock = (Stock) o;
        return Objects.equals(id, stock.id) &&
                Objects.equals(monthName, stock.monthName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, monthName);
    }
}