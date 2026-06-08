package com.pxc.restaurant_api.users.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserRegisterRequest {
    @NotBlank(message = "Name is required")
    @Size(max = 255, message = "Name must be less than 255 characters")
    private String name;

    @NotBlank(message = "Phone is required")
    @Size(min = 11, max = 11, message = "phone number must be 11 digit")
    private String phone;

    @NotBlank(message = "password is required")
    @Size(min = 6, max = 25, message = "password must be at least 6 digit")
    private String password;

    @NotBlank(message = "delivery location is required")
    private String deliveryLocation;

    @NotBlank(message = "delivery location is required")
    private String address;
}
