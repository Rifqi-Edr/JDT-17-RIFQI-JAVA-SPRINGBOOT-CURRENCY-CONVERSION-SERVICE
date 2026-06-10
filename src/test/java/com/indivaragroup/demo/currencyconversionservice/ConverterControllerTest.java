package com.indivaragroup.demo.currencyconversionservice;

import com.indivaragroup.demo.currencyconversionservice.config.RateProperties;
import com.indivaragroup.demo.currencyconversionservice.controller.ConverterController;
import com.indivaragroup.demo.currencyconversionservice.dto.ConversionRequest;
import com.indivaragroup.demo.currencyconversionservice.dto.ConversionResponse;
import com.indivaragroup.demo.currencyconversionservice.service.ConverterService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ConverterController.class)
class ConverterControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ConverterService converterService;

    @Test
    void testConvertEndpointSuccess() throws Exception {
        ConversionResponse mockResponse = new ConversionResponse(
                new BigDecimal("100"), "USD", "IDR",
                new BigDecimal("16000"), new BigDecimal("1600000")
        );

        when(converterService.processConversion(any(ConversionRequest.class))).thenReturn(mockResponse);

        mockMvc.perform(get("/api/converter")
                        .param("amount", "100")
                        .param("from", "USD")
                        .param("to", "IDR"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.result").value(1600000))
                .andExpect(jsonPath("$.from").value("USD"));
    }

    @Test
    void testConvertEndpointValidationFailsWhenAmountIsZero() throws Exception {
        mockMvc.perform(get("/api/converter")
                        .param("amount", "0")
                        .param("from", "USD")
                        .param("to", "IDR"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Amount must be greater than zero"));
    }

    @Test
    void testConvertEndpointValidationFailsWhenFromIsEmpty() throws Exception {
        mockMvc.perform(get("/api/converter")
                        .param("amount", "100")
                        .param("from", "")
                        .param("to", "IDR"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("From currency cannot be empty"));
    }

    @Test
    void testInfoEndpoint() throws Exception {
        mockMvc.perform(get("/api/info"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.applicationName").exists());
    }

    @Test
    void testRatesEndpoint() throws Exception {
        RateProperties.Rate rate1 = new RateProperties.Rate("USD", "IDR", new BigDecimal("16000"));

        when(converterService.getAllRates()).thenReturn(List.of(rate1));

        mockMvc.perform(get("/api/rates"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].from").value("USD"))
                .andExpect(jsonPath("$[0].rate").value(16000));
    }
}
