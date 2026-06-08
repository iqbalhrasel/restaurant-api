package com.pxc.restaurant_api.users.dtos;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class DelLocChangeRequest {
    @NotBlank(message = "delivery location is required")
    private String deliveryLocation;
}
