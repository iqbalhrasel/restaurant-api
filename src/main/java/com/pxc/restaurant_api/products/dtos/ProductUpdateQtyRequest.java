package com.pxc.restaurant_api.products.dtos;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class ProductUpdateQtyRequest {
    @NotNull(message = "Quantity required")
    @Positive(message = "Must have 1 or more quantity")
    private Integer quantity;
}
