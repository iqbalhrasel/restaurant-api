package com.pxc.restaurant_api.products.dtos;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class ProductUpdateCategoryRequest {
    @NotNull(message = "category id is required")
    @Positive
    private Integer categoryId;
}
