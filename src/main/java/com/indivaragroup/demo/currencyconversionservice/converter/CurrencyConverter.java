package com.indivaragroup.demo.currencyconversionservice.converter;

import com.indivaragroup.demo.currencyconversionservice.config.RateProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
@RequiredArgsConstructor
public class CurrencyConverter {

    private final RateProperties rateProperties;

    public BigDecimal convert(BigDecimal amount, String from, String to) {

        String fromUpper = from.trim().toUpperCase();
        String toUpper = to.trim().toUpperCase();

        if (fromUpper.equals(toUpper)) {
            return amount;
        }

        BigDecimal rate = getRate(fromUpper, toUpper);
        return amount.multiply(rate);
    }

    public BigDecimal getRate(String from, String to) {
        return rateProperties.rates().stream()
                .filter(r -> r.from().equalsIgnoreCase(from) && r.to().equalsIgnoreCase(to))
                .map(RateProperties.Rate::rate)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Conversion rate not found for " + from + " to " + to));
    }
}
