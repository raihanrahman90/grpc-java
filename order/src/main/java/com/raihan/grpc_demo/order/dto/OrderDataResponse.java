package com.raihan.grpc_demo.order.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class OrderDataResponse {

    private String orderId;

    private String status;

}
