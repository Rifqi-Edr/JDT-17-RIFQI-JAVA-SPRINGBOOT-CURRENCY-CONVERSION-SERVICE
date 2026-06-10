package com.indivaragroup.demo.currencyconversionservice.controller;

import com.indivaragroup.demo.currencyconversionservice.config.RateProperties;
import com.indivaragroup.demo.currencyconversionservice.dto.ConversionRequest;
import com.indivaragroup.demo.currencyconversionservice.dto.ConversionResponse;
import com.indivaragroup.demo.currencyconversionservice.service.ConverterService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class ConverterController {

    private final ConverterService converterService;

    @Value("${spring.application.name}")
    private String appName;

    @Value("${app.message}")
    private String appMessage;

    public ConverterController(ConverterService converterService) {
        this.converterService = converterService;
    }

    @GetMapping("/converter")
    public ConversionResponse convert(@Valid ConversionRequest request) {
        return converterService.processConversion(request);
    }

    @GetMapping("/info")
    public Map<String, String> getInfo() {
        return Map.of("applicationName", appName);
    }

    @GetMapping("/profile")
    public Map<String, String> getProfile() {
        return Map.of("message", appMessage);
    }

    @GetMapping("/rates")
    public List<RateProperties.Rate> getRates() {
        return converterService.getAllRates();
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        String errorMessage = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .findFirst()
                .map(error -> error.getDefaultMessage())
                .orElse("Invalid request");

        return ResponseEntity.badRequest().body(Map.of("message", errorMessage));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleIllegalArgument(IllegalArgumentException ex) {
        return ResponseEntity.badRequest().body(Map.of("message", ex.getMessage()));
    }
}
