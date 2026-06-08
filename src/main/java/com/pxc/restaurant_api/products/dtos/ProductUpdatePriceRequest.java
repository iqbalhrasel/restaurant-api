package com.pxc.restaurant_api.products.dtos;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductUpdatePriceRequest {
    @NotNull(message = "Quantity required")
    @Positive(message = "Price can't be zero or negative")
    private BigDecimal price;
}
