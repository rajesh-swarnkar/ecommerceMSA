package com.ecommerce.product_detail_service.repository;

import com.ecommerce.product_detail_service.entity.ProductDetail;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductDetailRepo extends JpaRepository<ProductDetail,Long> {
    List<ProductDetail> findByProductId(Long productId) ;
}
