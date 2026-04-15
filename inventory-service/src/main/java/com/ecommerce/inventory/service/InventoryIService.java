package com.ecommerce.inventory.service;

public interface InventoryIService {
    void addStock(Long productId, int quantity);

    int getStock(Long productId);

    void reduceStock(Long productId, int quantity,Long orderId);
}
