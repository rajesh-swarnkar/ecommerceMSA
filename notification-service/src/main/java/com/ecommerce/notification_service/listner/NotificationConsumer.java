package com.ecommerce.notification_service.listner;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class NotificationConsumer {
    @KafkaListener(topics = "order-topic")
    public void consume(String msg) {
        System.out.println("Notification: " + msg);
    }

}