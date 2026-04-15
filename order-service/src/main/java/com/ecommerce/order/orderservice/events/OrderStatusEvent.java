package com.ecommerce.order.orderservice.events;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrderStatusEvent {
    private Long orderId;
    private String status; // SUCCESS / FAILED
}
