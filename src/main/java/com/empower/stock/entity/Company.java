package com.empower.stock.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.List;
import java.util.Objects;

/**
 * Company Entity
 *
 * Represents a company with stock information.
 * One company can have multiple stock records.
 */
@Entity
@Table(name = "companies")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Company {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull(message = "Company name cannot be null")
    @NotBlank(message = "Company name cannot be blank")
    @Column(name = "name", nullable = false, length = 255)
    private String name;

    @NotNull(message = "Company symbol cannot be null")
    @NotBlank(message = "Company symbol cannot be blank")
    @Column(name = "symbol", nullable = false, unique = true, length = 20)
    private String symbol;

    @Column(name = "industry", length = 255)
    private String industry;

    @Column(name = "exchange", length = 50)
    private String exchange;

    @Min(value = 1800, message = "Founded year must be at least 1800")
    @Max(value = 2100, message = "Founded year cannot exceed 2100")
    @Column(name = "founded_year")
    private Integer foundedYear;

    @Column(name = "headquarters", length = 255)
    private String headquarters;

    @Column(name = "website", length = 255)
    private String website;

    /**
     * One-to-Many relationship with Stock entity
     * Cascade operations: When a company is deleted, all its stocks are also deleted
     * Orphan removal: When a stock is removed from the list, it's deleted from DB
     */
    @OneToMany(
        mappedBy = "company",
        cascade = CascadeType.ALL,
        orphanRemoval = true,
        fetch = FetchType.LAZY
    )
    @JsonManagedReference
    private List<Stock> stocks;

    @Override
    public String toString() {
        return "Company{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", symbol='" + symbol + '\'' +
                ", industry='" + industry + '\'' +
                ", exchange='" + exchange + '\'' +
                ", foundedYear=" + foundedYear +
                ", headquarters='" + headquarters + '\'' +
                ", website='" + website + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Company company = (Company) o;
        return Objects.equals(id, company.id) &&
                Objects.equals(symbol, company.symbol);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, symbol);
    }
}
