package com.ecommerce.order.orderservice.controller;


import com.ecommerce.order.orderservice.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<String> placeOrder(
            @RequestParam Long productId,
            @RequestParam int quantity) {

        return ResponseEntity.ok(service.placeOrder(productId, quantity));
    }

}
