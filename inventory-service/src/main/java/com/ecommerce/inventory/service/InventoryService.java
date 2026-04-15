package com.ecommerce.inventory.service;

import com.ecommerce.inventory.models.Inventory;
import com.ecommerce.inventory.repository.InventoryRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class InventoryService implements InventoryIService{
//    private Long lastProcessedOrderId;
    @Autowired
    private InventoryRepository inventoryRepository;

    @Override
    public void addStock(Long productId, int quantity) {

        Inventory inventory = inventoryRepository.findByProductId(productId)
                .orElse(new Inventory(null, productId, 0));

        inventory.setQuantity(inventory.getQuantity()+quantity);

        inventoryRepository.save(inventory);
    }

    @Override
    public int getStock(Long productId) {

        return inventoryRepository.findByProductId(productId)
            .map(Inventory::getQuantity)
            .orElse(0);
    }
    @Transactional
    @Override
    public void reduceStock(Long productId, int quantity,Long orderId) {

        Inventory inventory = inventoryRepository.findByProductId(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        if (orderId.equals(inventory.getLastProcessedOrderId())) {
            return; // already processed
        }

        if (inventory.getQuantity() < quantity) {
            throw new RuntimeException("Out of stock");
        }

        inventory.setQuantity(inventory.getQuantity() - quantity);

        inventoryRepository.save(inventory);
    }
}
