package com.raihan.grpc_demo.order.controller;

import com.raihan.grpc_demo.order.dto.OrderDataResponse;
import com.raihan.grpc_demo.order.service.OrderService;
import lombok.Data;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping
    public OrderDataResponse createOrder() {
        return orderService.createOrder("test-raihan");
    }

    // 🔹 DTO for request
    @Data
    public static class CreateOrderRequest {
        private String customerName;
        private List<ItemRequest> items;
    }

    @Data
    public static class ItemRequest {
        private String name;
        private int quantity;
    }
}
