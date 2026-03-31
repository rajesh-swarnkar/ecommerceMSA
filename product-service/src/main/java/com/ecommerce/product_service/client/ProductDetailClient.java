package com.ecommerce.product_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "product-detail-service")
public interface ProductDetailClient {

    @GetMapping("/details/{productId}")
    List<Object> getDetails(@PathVariable Long productId);
}