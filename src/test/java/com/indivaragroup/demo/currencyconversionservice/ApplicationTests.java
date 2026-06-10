package com.indivaragroup.demo.currencyconversionservice;

import com.indivaragroup.demo.currencyconversionservice.config.RateProperties;
import org.junit.jupiter.api.Test;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest

@EnableConfigurationProperties(RateProperties.class)
class ApplicationTests {

	@Test
	void contextLoads() {
	}

}
