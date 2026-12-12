package com.mahzad.saga.order_service.controller;

import com.mahzad.saga.order_service.dto.OrderRequest;
import com.mahzad.saga.order_service.service.OrderService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final OrderService orderService;
    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public String createOrder(OrderRequest orderRequest) {
        return orderService.createOrder(orderRequest);
    }
}
