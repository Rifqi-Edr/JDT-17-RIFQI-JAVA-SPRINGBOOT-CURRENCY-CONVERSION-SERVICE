package com.indivaragroup.demo.currencyconversionservice.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ConversionRequest {
        @NotNull(message = "Amount must be available")
        @Positive(message = "Amount must be greater than zero")
        private BigDecimal amount;

        @NotBlank(message = "From currency cannot be empty")
        private String from;

        @NotBlank(message = "To currency cannot be empty")
        private String to;
}
