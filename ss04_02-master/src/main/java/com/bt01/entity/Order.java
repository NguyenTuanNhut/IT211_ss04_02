package com.bt01.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class Order {
    private String orderId;
    private String customerName;
    private String address;
    private String productId;
    private int quantity;
}
