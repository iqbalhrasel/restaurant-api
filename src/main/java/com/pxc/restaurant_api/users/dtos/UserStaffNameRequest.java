package com.pxc.restaurant_api.users.dtos;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UserStaffNameRequest {
    @NotBlank(message = "Name is required")
    private String name;
}
