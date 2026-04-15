package com.ecommerce.order.orderservice.service;

import com.ecommerce.order.orderservice.events.OrderStatusEvent;
import com.ecommerce.order.orderservice.models.Orders;
import com.ecommerce.order.orderservice.repository.OrderRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class OrderStatusConsumer {

    private final OrderRepository repository;

    public OrderStatusConsumer(OrderRepository repository) {
        this.repository = repository;
    }

    @KafkaListener(topics = "order-status-topic", groupId = "order-group")
    public void consume(OrderStatusEvent event) {

        Orders order = repository.findById(event.getOrderId())
                .orElseThrow();

        order.setStatus(event.getStatus());
        repository.save(order);
    }
}
