package com.ecommerce.order.orderservice.service;

import com.ecommerce.order.orderservice.client.InventoryClient;
import com.ecommerce.order.orderservice.repository.OrderRepository;

public interface OrderService {
    public String placeOrder(Long productId, int quantity);
}
