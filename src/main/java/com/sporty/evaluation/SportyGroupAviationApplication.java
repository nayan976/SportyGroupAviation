package com.sporty.evaluation;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients(basePackages = {"com.sporty.evaluation.configuration.client"})
public class SportyGroupAviationApplication {

	public static void main(String[] args) {
		SpringApplication.run(SportyGroupAviationApplication.class, args);
	}
}
