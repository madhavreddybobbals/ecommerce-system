package com.ecommerce.order.orderservice.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class OrderEvent {
    private Long productId;
    private int quantity;
}
