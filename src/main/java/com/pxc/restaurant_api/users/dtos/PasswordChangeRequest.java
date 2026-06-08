package com.pxc.restaurant_api.users.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class PasswordChangeRequest {
    @NotBlank(message = "Old password is required")
    @Size(min = 6, max = 25, message = "password must be at least 6 digit")
    private String oldPassword;

    @NotBlank(message = "New password is required")
    @Size(min = 6, max = 25, message = "password must be at least 6 digit")
    private String newPassword;
}
