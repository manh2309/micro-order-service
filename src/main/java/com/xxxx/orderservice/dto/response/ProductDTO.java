package com.xxxx.orderservice.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductDTO {
    private String id;
    private Integer stock;
    private Integer price;
}
