package com.ecommerce.product_detail_service.controller;

import com.ecommerce.product_detail_service.entity.ProductDetail;
import com.ecommerce.product_detail_service.repository.ProductDetailRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/details")
public class ProductDetailController {

    @Autowired
    private ProductDetailRepo repo;

    @PostMapping
    public ProductDetail add(@RequestBody ProductDetail d) {
        return repo.save(d);
    }

    @GetMapping("/{productId}")
    public List<ProductDetail> get(@PathVariable Long productId) {
        return repo.findByProductId(productId);
    }
}