package com.raihan.grpc_demo.order.service;

import com.raihan.grpc_demo.kitchen.KitchenServiceGrpc;
import com.raihan.grpc_demo.kitchen.OrderRequest;
import com.raihan.grpc_demo.kitchen.OrderResponse;
import com.raihan.grpc_demo.kitchen.Item;
import com.raihan.grpc_demo.order.dto.OrderDataResponse;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class OrderService {

    @GrpcClient("kitchen-service")
    private KitchenServiceGrpc.KitchenServiceBlockingStub kitchenStub;

    public OrderDataResponse createOrder(String customerName) {

        String orderId = UUID.randomUUID().toString();

        OrderRequest request = OrderRequest.newBuilder()
                .setOrderId(orderId)
                .setCustomerName(customerName)
                .addItems(
                        Item.newBuilder()
                                .setName("Coffee")
                                .setQuantity(1)
                                .build()
                )
                .build();
        OrderResponse response = kitchenStub.processOrder(request);
        return new OrderDataResponse(response.getOrderId(), response.getStatus());
    }
}