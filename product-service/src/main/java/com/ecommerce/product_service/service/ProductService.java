package com.ecommerce.product_service.service;

import com.ecommerce.common.exception.ResourceNotFoundException;
import com.ecommerce.product_service.client.ProductDetailClient;
import com.ecommerce.product_service.entity.Product;
import com.ecommerce.product_service.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repo;

    @Autowired
    private ProductDetailClient client;

    public Product save(Product p) {
        return repo.save(p);
    }

    public Map<String, Object> getProductWithDetails(Long id) {
        Product product = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException(id + " product not found"));
        List<Object> details = client.getDetails(id);

        Map<String, Object> result = new HashMap<>();
        result.put("product", product);
        result.put("details", details);

        return result;
    }

    public String removeProduct(Long id) {
        repo.deleteById(id);
        return "removed";
    }

    public List<Product> getAllProducts() {

        return repo.findAll();
    }
}