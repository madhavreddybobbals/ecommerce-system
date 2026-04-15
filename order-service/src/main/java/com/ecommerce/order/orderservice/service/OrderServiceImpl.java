package com.ecommerce.order.orderservice.service;

import com.ecommerce.order.orderservice.client.InventoryClient;
import com.ecommerce.order.orderservice.client.ProductClient;
import com.ecommerce.order.orderservice.dto.OrderEvent;
import com.ecommerce.order.orderservice.events.OrderCreatedEvent;
import com.ecommerce.order.orderservice.kafka.OrderProducer;
import com.ecommerce.order.orderservice.kafka.OrderProducer;
import com.ecommerce.order.orderservice.models.Orders;
import com.ecommerce.order.orderservice.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderServiceImpl implements OrderService{

/*

    private final OrderRepository repository;
//    private final ProductClient productClient;
//    private final InventoryClient inventoryClient;


    public OrderServiceImpl(OrderRepository repository
//                            ProductClient productClient,
//                            InventoryClient inventoryClient
    ) {
        this.repository = repository;
//        this.productClient = productClient;
//        this.inventoryClient = inventoryClient;
    }

 */
private final OrderRepository repository;
    private final OrderProducer orderProducer;

    public OrderServiceImpl(OrderRepository repository, OrderProducer orderProducer) {
        this.repository = repository;
        this.orderProducer = orderProducer;
    }


    @Override
    public String placeOrder(Long productId, int quantity) {
        /*
        try {
            // Step 1: Validate product
            productClient.getProduct(productId);

            // Step 2: Check stock
            int stock = inventoryClient.getStock(productId);

            if (stock < quantity) {
                throw new RuntimeException("Out of stock");
            }

            // Step 3: Reduce stock
            inventoryClient.reduceStock(productId, quantity);

            // Step 4: Save order
            Orders order = new Orders(null, productId, quantity, "CREATED");
            repository.save(order);


            return "Order placed successfully";

        } catch (Exception e) {

            // COMPENSATION
            inventoryClient.addStock(productId, quantity);

            Orders order = new Orders(null, productId, quantity, "FAILED");
            repository.save(order);


            return "Order failed and rolled back";
        }

   return "Order placed (PENDING)";

         */

        // Step 1: Save order as PENDING
        Orders order = new Orders(null, productId, quantity, "PENDING");
        Orders saved = repository.save(order);

        // Step 2: Send event to Kafka
        orderProducer.sendOrderCreated(
                new OrderCreatedEvent(saved.getId(), productId, quantity)
        );

        return "Order placed (awaiting confirmation)";
    }
}
