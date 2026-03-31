package com.ecommerce.order_service.service;

import com.ecommerce.order_service.client.CartClient;
import com.ecommerce.order_service.entity.Cart;
import com.ecommerce.order_service.entity.Order;
import com.ecommerce.order_service.entity.OrderItem;
import com.ecommerce.order_service.repository.OrderItemRepository;
import com.ecommerce.order_service.repository.OrderRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {
    private static final Logger log = LoggerFactory.getLogger(OrderService.class);

    @Autowired
    private CartClient cartClient;

    @Autowired
    private OrderRepository orderRepo;

    @Autowired
    private OrderItemRepository itemRepo;

    public Order placeOrder() {

        List<Cart> cartItems = cartClient.getCart();

        double total = 0;

        Order order = new Order();
        order.setStatus("PLACED");

        order = orderRepo.save(order);
        log.info("order :{}",order);
        for (Cart c : cartItems) {

            OrderItem item = new OrderItem();
            item.setOrderId(order.getId());
            item.setProductId(c.getProductId());
            item.setQuantity(c.getQuantity());

            // For now dummy price (later call product-detail-service)
            item.setPrice(999.0);

            total += item.getPrice() * item.getQuantity();
            log.info("order total :{}",total);
            itemRepo.save(item);
        }

        order.setTotalAmount(total);
        log.info("order final price: {}", order);
        return orderRepo.save(order);
    }
}