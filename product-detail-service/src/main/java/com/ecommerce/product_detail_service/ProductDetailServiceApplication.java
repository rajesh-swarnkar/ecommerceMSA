package com.ecommerce.product_detail_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.ecommerce")
public class ProductDetailServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProductDetailServiceApplication.class, args);
	}

}
