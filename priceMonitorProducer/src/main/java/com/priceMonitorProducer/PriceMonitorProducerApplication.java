package com.priceMonitorProducer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class PriceMonitorProducerApplication {

	public static void main(String[] args) {
		SpringApplication.run(PriceMonitorProducerApplication.class, args);
	}

}
