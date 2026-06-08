package com.pxc.restaurant_api.auth;

import com.pxc.restaurant_api.users.UserRole;
import lombok.Data;

@Data
public class LoginResponse {
    private String name;
    private UserRole userRole;
}
