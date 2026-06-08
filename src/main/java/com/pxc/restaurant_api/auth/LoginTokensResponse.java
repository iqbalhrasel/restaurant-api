package com.pxc.restaurant_api.auth;

import com.pxc.restaurant_api.auth.jwt.Jwt;
import com.pxc.restaurant_api.users.UserRole;
import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class LoginTokensResponse {
    private Jwt accessToken;
    private Jwt refreshToken;
    private UserRole userRole;
}
