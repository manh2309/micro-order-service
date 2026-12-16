package com.xxxx.orderservice.clients.impl;

import com.xxxx.orderservice.clients.ProductClient;
import com.xxxx.orderservice.dto.BaseResponse;
import com.xxxx.orderservice.dto.clients.request.DeductStockReq;
import com.xxxx.orderservice.dto.clients.request.ProductFilter;
import com.xxxx.orderservice.dto.request.CreateOrderItemReq;
import com.xxxx.orderservice.dto.response.ProductDTO;
import com.xxxx.orderservice.exception.ApplicationException;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ProductClientImpl implements ProductClient {
    private final WebClient webClient;

    @Override
    public List<ProductDTO> getProductsByIds(ProductFilter productFilter) {
        BaseResponse<List<ProductDTO>> response = webClient
                .post()
                .uri("/products/search")
                .bodyValue(productFilter)
                .retrieve()
                .onStatus(HttpStatusCode::isError, res ->
                        res.bodyToMono(BaseResponse.class)
                                .map(body -> new ApplicationException(body.getMessage())))
                .bodyToMono(new ParameterizedTypeReference<BaseResponse<List<ProductDTO>>>() {
                })
                .block();
        if(response == null || response.getData() == null) {
            throw new ApplicationException("Không thể lấy thông tin sản phẩm từ Product service");
        }
        return response.getData();
    }

    @Override
    public void deductStock(DeductStockReq items) {
            webClient
                    .post()
                    .uri("/products/deduct-stock")
                    .bodyValue(items)
                    .retrieve()
                    .onStatus(HttpStatusCode::isError, res ->
                            res.bodyToMono(BaseResponse.class)
                                    .map(body -> new ApplicationException(body.getMessage())))
                    .toBodilessEntity()
                    .block();
    }
}
