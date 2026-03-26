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

/**
 * Company Data Transfer Object
 *
 * Used for API responses and requests related to company information.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@EqualsAndHashCode
public class CompanyDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    @JsonProperty("name")
    private String name;

    @JsonProperty("symbol")
    private String symbol;

    @JsonProperty("industry")
    private String industry;

    @JsonProperty("exchange")
    private String exchange;

    @JsonProperty("foundedYear")
    private Integer foundedYear;

    @JsonProperty("headquarters")
    private String headquarters;

    @JsonProperty("website")
    private String website;

}
