package com.raihan.grpc_demo.kitchen.service;

import com.raihan.grpc_demo.kitchen.KitchenServiceGrpc;
import com.raihan.grpc_demo.kitchen.OrderRequest;
import com.raihan.grpc_demo.kitchen.OrderResponse;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;

@GrpcService
public class KitchenServiceImpl extends KitchenServiceGrpc.KitchenServiceImplBase {

    @Override
    public void processOrder(OrderRequest request,
                             StreamObserver<OrderResponse> responseObserver) {
        System.out.println("Received order for: " + request.getOrderId());
        System.out.println("Customer Name: " + request.getCustomerName());

        request.getItemsList().forEach(item -> {
            System.out.println("Item: " + item.getName() + ", Quantity: " + item.getQuantity());
        });

        String status = "PREPARING";
        OrderResponse response = OrderResponse.newBuilder()
                .setOrderId(request.getOrderId())
                .setStatus(status)
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}
