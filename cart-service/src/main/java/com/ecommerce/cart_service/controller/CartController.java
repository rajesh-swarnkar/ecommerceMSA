package com.ecommerce.cart_service.controller;

import com.ecommerce.cart_service.entity.Cart;
import com.ecommerce.cart_service.repository.CartRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private CartRepo repo;

    @PostMapping
    public Cart add(@RequestBody Cart c) {
        return repo.save(c);
    }

    @GetMapping
    public List<Cart> getAll() {
        return repo.findAll();
    }
}