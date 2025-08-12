package com.seniorpicpay.seniorpicpay;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jdbc.repository.config.EnableJdbcAuditing;

@EnableJdbcAuditing
@SpringBootApplication
public class SeniorpicpayApplication {

	public static void main(String[] args) {
		SpringApplication.run(SeniorpicpayApplication.class, args);
	}

}
