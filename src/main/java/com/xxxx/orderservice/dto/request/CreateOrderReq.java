package com.xxxx.orderservice.dto.request;

import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
public class CreateOrderReq {
    @NotEmpty
    private String customerId;
    private Integer totalAmount;
    List<CreateOrderItemReq> items;
}
