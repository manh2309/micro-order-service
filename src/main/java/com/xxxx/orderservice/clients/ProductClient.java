package com.xxxx.orderservice.clients;

import com.xxxx.orderservice.dto.clients.request.DeductStockReq;
import com.xxxx.orderservice.dto.clients.request.ProductFilter;
import com.xxxx.orderservice.dto.request.CreateOrderItemReq;
import com.xxxx.orderservice.dto.response.ProductDTO;

import java.util.List;

public interface ProductClient {
    List<ProductDTO> getProductsByIds(ProductFilter productFilter);
    void deductStock(DeductStockReq items);
}
