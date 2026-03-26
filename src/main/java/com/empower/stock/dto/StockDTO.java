package com.empower.stock.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.EqualsAndHashCode;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * Stock Data Transfer Object
 *
 * Used for API responses and requests related to stock data.
 * Supports both BigDecimal (precise) and numeric (Number) representations.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@EqualsAndHashCode
public class StockDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    @JsonProperty("monthName")
    private String monthName;

    @JsonProperty("open")
    private Number open;

    @JsonProperty("high")
    private Number high;

    @JsonProperty("low")
    private Number low;

    @JsonProperty("close")
    private Number close;

    @JsonProperty("volume")
    private Long volume;

}
