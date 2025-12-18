package com.ecommerce_project.ecommerce;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class EcommerceApplication {

	public static void main(String[] args) {
		SpringApplication.run(EcommerceApplication.class, args);

//		new Thread( ()-> System.out.println("hello")).start();
		System.out.println("JDBC URL = " + System.getProperty("spring.datasource.url"));
	}

}
