package com.pxc.restaurant_api.orders.dtos;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class OrderItemDto {
    @NotNull
    @Positive
    private Integer productId;

    @NotNull
    @Positive
    private Integer quantity;
}
