package com.xxxx.orderservice.dto.request;

import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CreateOrderItemReq {
    private String orderId;
    @NotEmpty
    private String productId;
    private Integer quantity;
}
