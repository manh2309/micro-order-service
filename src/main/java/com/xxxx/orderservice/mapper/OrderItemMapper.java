package com.xxxx.orderservice.mapper;

import com.xxxx.orderservice.dto.request.CreateOrderItemReq;
import com.xxxx.orderservice.dto.request.CreateOrderReq;
import com.xxxx.orderservice.entity.OrderItem;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface OrderItemMapper {
    List<OrderItem> toEntity(List<CreateOrderItemReq> req);
}
