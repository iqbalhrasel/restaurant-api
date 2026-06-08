package com.pxc.restaurant_api.auth;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class LoginRequest {
    @NotBlank(message = "Phone is required")
    @Size(min = 11, max = 11, message = "phone number must be 11 digit")
    private String phone;

    @NotBlank(message = "password is required")
    @Size(min = 6, max = 25, message = "password must be at least 6 digit")
    private String password;
}
