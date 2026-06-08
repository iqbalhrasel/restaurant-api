package com.pxc.restaurant_api.products.dtos;

import com.pxc.restaurant_api.products.AvailableStatus;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductDto {
    private Integer id;
    private String title;
    private String description;
    private AvailableStatus status;
    private Integer quantity;
    private BigDecimal price;
}
