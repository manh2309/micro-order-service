package com.xxxx.orderservice.dto.request;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CreateOrderItemReq {
    @NotEmpty
    private String productId;

    @NotNull
    private Integer quantity;
}
