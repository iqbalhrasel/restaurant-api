package com.pxc.restaurant_api.users.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class PhoneChangeRequest {
    @NotBlank(message = "Phone is required")
    @Size(min = 11, max = 11, message = "phone number must be 11 digit")
    private String phone;
}
