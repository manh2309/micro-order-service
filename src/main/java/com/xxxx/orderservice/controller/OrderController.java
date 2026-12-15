package com.xxxx.orderservice.controller;

import com.xxxx.orderservice.dto.BaseResponse;
import com.xxxx.orderservice.dto.request.CreateOrderReq;
import com.xxxx.orderservice.entity.Order;
import com.xxxx.orderservice.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/orders")
public class OrderController {
    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<BaseResponse<Order>> create(@RequestBody @Valid CreateOrderReq createOrderReq) {
        return ResponseEntity.ok(new BaseResponse<>(orderService.create(createOrderReq), "success"));
    }
}
