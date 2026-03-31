package com.ecommerce.product_service.controller;

import com.ecommerce.product_service.entity.Product;
import com.ecommerce.product_service.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService service;

    @PostMapping
    public Product add(@RequestBody Product p) {
        return service.save(p);
    }

    @GetMapping("/{id}")
    public Map<String, Object> get(@PathVariable Long id) {
        return service.getProductWithDetails(id);
    }

    @DeleteMapping("/{id}")
    public String remove(@PathVariable Long id){
        return  service.removeProduct(id);
    }

    @GetMapping
    public List<Product> getAllProducts(){
        return service.getAllProducts();
    }
}