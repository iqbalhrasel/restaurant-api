package com.pxc.restaurant_api.orders.dtos;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

@Data
public class ModifyOrderProduct {
    @NotNull
    @Positive
    private Long id;

    @NotNull
    @PositiveOrZero
    private Integer quantity;
}
