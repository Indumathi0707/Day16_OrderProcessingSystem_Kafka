package com.example.orderprocessingservice.kafka;

import com.example.orderprocessingservice.entity.Order;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class OrderConsumer {

    @KafkaListener(topics = "order-topic", groupId = "order-group")
    public void consumeOrder(Order order) {
        System.out.println("Received Order: " + order);
    }
}
