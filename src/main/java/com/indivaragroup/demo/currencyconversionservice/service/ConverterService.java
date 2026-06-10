package com.indivaragroup.demo.currencyconversionservice.service;

import com.indivaragroup.demo.currencyconversionservice.config.RateProperties;
import com.indivaragroup.demo.currencyconversionservice.converter.CurrencyConverter;
import com.indivaragroup.demo.currencyconversionservice.dto.ConversionRequest;
import com.indivaragroup.demo.currencyconversionservice.dto.ConversionResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ConverterService {

    private final CurrencyConverter currencyConverter;
    private final RateProperties rateProperties;

    public ConversionResponse processConversion(ConversionRequest request) {
        String from = request.getFrom().toUpperCase();
        String to = request.getTo().toUpperCase();

        BigDecimal rate = currencyConverter.getRate(from, to);
        BigDecimal result = currencyConverter.convert(request.getAmount(), from, to);

        return new ConversionResponse(
                request.getAmount(),
                from,
                to,
                rate,
                result
        );
    }

    public List<RateProperties.Rate> getAllRates() {
        return rateProperties.rates();
    }
}
