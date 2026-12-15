package com.xxxx.orderservice.clients.impl;

import com.xxxx.orderservice.clients.ProductClient;
import com.xxxx.orderservice.dto.BaseResponse;
import com.xxxx.orderservice.dto.clients.request.ProductFilter;
import com.xxxx.orderservice.dto.response.ProductDTO;
import com.xxxx.orderservice.exception.ApplicationException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ProductClientImpl implements ProductClient {
    private final WebClient.Builder webClient;

    @Value("${clients.product.url}")
    private String productUrl;

    @Override
    public List<ProductDTO> getProductsByIds(ProductFilter productFilter) {
        WebClient.Builder webClientBuilder = WebClient.builder();
        BaseResponse<List<ProductDTO>> response = webClientBuilder.build()
                .post()
                .uri(productUrl + "/products/search")
                .bodyValue(productFilter)
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<BaseResponse<List<ProductDTO>>>() {
                })
                .block();
        if(response == null || response.getData() == null) {
            throw new ApplicationException("Không thể lấy thông tin sản phẩm ừ Product service");
        }
        return response.getData();
    }
}
