package com.ecommerce.order_service.client;

import com.ecommerce.order_service.entity.Cart;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@FeignClient(name = "cart-service")
public interface CartClient {

    @GetMapping("/cart")
    List<Cart> getCart();
}