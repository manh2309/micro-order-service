package com.xxxx.orderservice.service.impl;

import com.xxxx.orderservice.clients.ProductClient;
import com.xxxx.orderservice.dto.clients.request.DeductStockReq;
import com.xxxx.orderservice.dto.clients.request.ProductFilter;
import com.xxxx.orderservice.dto.request.CreateOrderItemReq;
import com.xxxx.orderservice.dto.request.CreateOrderReq;
import com.xxxx.orderservice.dto.response.ProductDTO;
import com.xxxx.orderservice.entity.Order;
import com.xxxx.orderservice.entity.OrderItem;
import com.xxxx.orderservice.enums.OrderStatus;
import com.xxxx.orderservice.exception.ApplicationException;
import com.xxxx.orderservice.mapper.OrderMapper;
import com.xxxx.orderservice.repository.OrderItemRepository;
import com.xxxx.orderservice.repository.OrderRepository;
import com.xxxx.orderservice.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl  implements OrderService {

    private final OrderMapper orderMapper;
    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final ProductClient productClient;


    @Override
    @Transactional
    public Order create(CreateOrderReq createOrderReq) {
        List<String> productIds = createOrderReq.getOrderItems().stream()
                .map(CreateOrderItemReq::getProductId)
                .distinct()
                .toList();

        List<ProductDTO> products = productClient.getProductsByIds(new ProductFilter(productIds));

        Map<String, ProductDTO> productDTOMap = new HashMap<>();
        products.forEach(product -> {
            productDTOMap.put(product.getId(), product);
        });

        int totalAmount = 0;

        List<OrderItem>  orderItems = new ArrayList<>();
        for(CreateOrderItemReq itemDTO : createOrderReq.getOrderItems()) {
            ProductDTO productDTO = productDTOMap.get(itemDTO.getProductId());
            if(productDTO == null) {
                throw new ApplicationException("Product " + itemDTO.getProductId() + " không tồn tại");
            }

            if(itemDTO.getQuantity() > productDTO.getStock()) {
                throw new ApplicationException("Product " + itemDTO.getProductId() + " không đủ số lượng");
            }

            productDTO.setStock(productDTO.getStock() - itemDTO.getQuantity());

            Integer price = productDTO.getPrice();
            OrderItem orderItem = new OrderItem();
            orderItem.setProductId(itemDTO.getProductId());
            orderItem.setQuantity(itemDTO.getQuantity());
            orderItem.setPrice(price);

            orderItems.add(orderItem);
            totalAmount += (price * itemDTO.getQuantity());
        }

        Order order = orderMapper.toEntity(createOrderReq);
        order.setTotalAmount(totalAmount);
        order.setStatus(OrderStatus.APPROVED.name());
        Order createdOrder = orderRepository.save(order);

        orderItems.forEach(orderItem -> orderItem.setOrderId(createdOrder.getId()));
        orderItemRepository.saveAll(orderItems);
        productClient.deductStock(new DeductStockReq(createOrderReq.getOrderItems()));
        return createdOrder;
    }
}
