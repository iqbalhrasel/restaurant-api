package com.pxc.restaurant_api.orders.dtos;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.List;

@Data
public class ModifyOrderRequest {
    @NotEmpty(message = "Items list cannot be empty")
    @Valid
    private List<ModifyOrderProduct> orderProducts;

    private List<AdditionalProduct> additionalProducts;
}

