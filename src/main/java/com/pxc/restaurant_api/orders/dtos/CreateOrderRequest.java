package com.pxc.restaurant_api.orders.dtos;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.List;

@Data
public class CreateOrderRequest {
    @NotBlank(message = "Name is required")
    @Size(max = 255, message = "Name must be less than 255 characters")
    private String name;

    @NotBlank(message = "Phone is required")
    @Size(min = 11, max = 11, message = "phone number must be 11 digit")
    private String phone;

    @NotBlank(message = "delivery location is required")
    private String deliveryLocation;

    @NotBlank(message = "address is required")
    private String address;

    @NotEmpty(message = "Items list cannot be empty")
    @Valid
    private List<OrderItemDto> orderItems;
}
