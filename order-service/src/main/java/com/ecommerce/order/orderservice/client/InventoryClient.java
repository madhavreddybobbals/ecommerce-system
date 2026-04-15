package com.ecommerce.order.orderservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "inventory-service", url = "http://localhost:8082")
public interface InventoryClient {

    @GetMapping("/inventory/{productId}")
    int getStock(@PathVariable Long productId);

    @PutMapping("/inventory/reduce")
    void reduceStock(@RequestParam Long productId,
                     @RequestParam int quantity);

    @PostMapping("/inventory/add")
    void addStock(@RequestParam Long productId,
                  @RequestParam int quantity);
}