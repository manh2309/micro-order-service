package com.xxxx.orderservice.dto.clients.request;

import com.xxxx.orderservice.dto.request.CreateOrderItemReq;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DeductStockReq {
    @NotEmpty
    List<CreateOrderItemReq> items;
}
