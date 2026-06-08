package com.pxc.restaurant_api.users.dtos;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AddressChangeRequest {
    @NotBlank(message = "address is required")
    private String address;
}
