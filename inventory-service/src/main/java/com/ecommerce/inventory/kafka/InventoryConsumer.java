package com.ecommerce.inventory.kafka;

import com.ecommerce.inventory.events.OrderCreatedEvent;
import com.ecommerce.inventory.service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.RetryableTopic;
import org.springframework.stereotype.Service;
//import org.springframework.retry.annotation.Backoff;


//Actually not required as inventory is prosducer
@Service
public class InventoryConsumer {

    @Autowired
    private InventoryService inventoryService;

    @KafkaListener(topics = "order-created-topic", groupId = "inventory-group")
    @RetryableTopic(
            attempts = "3",
//            backoff = @Backoff(delay = 2000),
            dltTopicSuffix = "-dlt"
    )
    public void consume(OrderCreatedEvent event) {

        System.out.println("Received Event: " + event);

        inventoryService.reduceStock(
                event.getProductId(),
                event.getQuantity(),
                event.getOrderId()
        );
    }
}
