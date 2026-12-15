package com.xxxx.orderservice.service;

import com.xxxx.orderservice.dto.request.CreateOrderReq;
import com.xxxx.orderservice.entity.Order;

public interface OrderService {
    Order create(CreateOrderReq createOrderReq);
}
