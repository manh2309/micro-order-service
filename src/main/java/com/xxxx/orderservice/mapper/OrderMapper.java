package com.xxxx.orderservice.mapper;

import com.xxxx.orderservice.dto.request.CreateOrderReq;
import com.xxxx.orderservice.entity.Order;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface OrderMapper {
    Order toEntity(CreateOrderReq createOrderReq);
}
