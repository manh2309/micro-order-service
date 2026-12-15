package com.xxxx.orderservice.service.impl;

import com.xxxx.orderservice.dto.request.CreateOrderReq;
import com.xxxx.orderservice.entity.Order;
import com.xxxx.orderservice.entity.OrderItem;
import com.xxxx.orderservice.mapper.OrderItemMapper;
import com.xxxx.orderservice.mapper.OrderMapper;
import com.xxxx.orderservice.repository.OrderItemRepository;
import com.xxxx.orderservice.repository.OrderRepository;
import com.xxxx.orderservice.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl  implements OrderService {

    private final OrderMapper orderMapper;
    private final OrderItemMapper orderItemMapper;
    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;


    @Override
    public Order create(CreateOrderReq createOrderReq) {
        Order order = orderMapper.toEntity(createOrderReq);
        var createdOrder = orderRepository.save(order);
        List<OrderItem>  orderItems = orderItemMapper.toEntity(createOrderReq.getItems());
        orderItems.forEach(item -> item.setOrderId(createdOrder.getId()));
        orderItemRepository.saveAll(orderItems);
        return createdOrder;
    }
}
