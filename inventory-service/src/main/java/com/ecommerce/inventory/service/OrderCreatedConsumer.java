package com.ecommerce.inventory.service;

import com.ecommerce.inventory.events.OrderCreatedEvent;
import com.ecommerce.inventory.events.OrderStatusEvent;
import com.ecommerce.inventory.kafka.InventoryProducer;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class OrderCreatedConsumer {

    private final InventoryService inventoryService;
    private final InventoryProducer producer;

    public OrderCreatedConsumer(InventoryService inventoryService,
                                InventoryProducer producer) {
        this.inventoryService = inventoryService;
        this.producer = producer;
    }

    @KafkaListener(topics = "order-created-topic", groupId = "inventory-group")
    public void consume(OrderCreatedEvent event) {

        try {
            inventoryService.reduceStock(
                    event.getProductId(),
                    event.getQuantity(),
                    event.getOrderId()
            );

            // SUCCESS EVENT
            producer.sendStatus(
                    new OrderStatusEvent(event.getOrderId(), "SUCCESS")
            );

        } catch (Exception e) {

            // FAILURE EVENT
            producer.sendStatus(
                    new OrderStatusEvent(event.getOrderId(), "FAILED")
            );
        }
    }
}
