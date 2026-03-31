package com.ecommerce.order_service.controller;

import com.ecommerce.order_service.entity.Order;
import com.ecommerce.order_service.service.OrderService;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/orders")
public class OrderController {

    private static final Logger log = LoggerFactory.getLogger(OrderController.class);

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    @Autowired
    private OrderService service;

    @PostMapping("/checkout")
    public String checkout() {
        Order order = service.placeOrder();
        log.info("order placed , now sending notification to kafka!!!");
        kafkaTemplate.send("order-topic", "Order Placed with ID:"+order.getId())
                .whenComplete((result, ex) -> {
                    if (ex == null) {
                        log.info("Sent message to offset: {}" , result.getRecordMetadata().offset());
                    } else {
                        log.error("Failed to send: {}" , ex.getMessage());
                    }
                });
        return "Order Placed successful Your order ID: "+ order.getId();
    }
}