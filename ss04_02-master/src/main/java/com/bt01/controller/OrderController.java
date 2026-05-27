package com.bt01.controller;

import com.bt01.entity.Order;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1")
public class OrderController {
    @PostMapping("/orders")
    public Order createOrder(@RequestBody Order order) {

        // Sinh ID tự động
        order.setOrderId(
                UUID.randomUUID().toString()
        );

        return order;
    }
}
