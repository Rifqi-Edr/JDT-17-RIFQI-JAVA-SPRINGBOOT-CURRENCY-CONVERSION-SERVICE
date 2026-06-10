package com.indivaragroup.demo.currencyconversionservice;

import com.indivaragroup.demo.currencyconversionservice.config.RateProperties;
import com.indivaragroup.demo.currencyconversionservice.converter.CurrencyConverter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CurrencyConverterTest {

    private CurrencyConverter currencyConverter;

    @BeforeEach
    void setUp() {
        RateProperties.Rate rate1 = new RateProperties.Rate("USD", "IDR", new BigDecimal("16000"));
        RateProperties.Rate rate2 = new RateProperties.Rate("IDR", "USD", new BigDecimal("0.0000625"));
        RateProperties rateProperties = new RateProperties(List.of(rate1, rate2));

        currencyConverter = new CurrencyConverter(rateProperties);
    }

    @Test
    void testSuccessfulConversion() {
        BigDecimal result = currencyConverter.convert(new BigDecimal("100"), "USD", "IDR");
        assertEquals(new BigDecimal("1600000"), result);
    }

    @Test
    void testSameCurrencyConversion() {
        BigDecimal result = currencyConverter.convert(new BigDecimal("100"), "USD", "USD");
        assertEquals(new BigDecimal("100"), result, "Conversion to same currency should return original amount");
    }
}
