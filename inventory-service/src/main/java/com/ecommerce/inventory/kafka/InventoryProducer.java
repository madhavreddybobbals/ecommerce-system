package com.ecommerce.inventory.kafka;

import com.ecommerce.inventory.events.OrderStatusEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class InventoryProducer {

    private final KafkaTemplate<String, OrderStatusEvent> kafkaTemplate;

    public InventoryProducer(KafkaTemplate<String, OrderStatusEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendStatus(OrderStatusEvent event) {
        kafkaTemplate.send("order-status-topic", event);
    }
}
