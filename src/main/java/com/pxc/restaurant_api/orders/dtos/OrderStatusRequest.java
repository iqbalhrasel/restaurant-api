package com.pxc.restaurant_api.orders.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class OrderStatusRequest {
    @NotNull
    @Positive
    private Long orderId;

    @NotBlank(message = "phone is required")
    @Size(min = 11, max = 11, message = "phone number must be 11 digit")
    private String phone;
}
