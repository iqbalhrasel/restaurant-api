package com.pxc.restaurant_api.products.dtos;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ProductUpdateEnabledRequest {
    @NotNull(message = "Must provide value")
    private final Boolean enabled;
}
