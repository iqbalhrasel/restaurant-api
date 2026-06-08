package com.pxc.restaurant_api.auth;

import com.pxc.restaurant_api.auth.jwt.Jwt;
import com.pxc.restaurant_api.auth.jwt.JwtConfig;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@AllArgsConstructor
@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthService authService;
    private final JwtConfig jwtConfig;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody @Valid LoginRequest request,
                                               HttpServletResponse httpResponse){
        var tokensResponse = authService.login(request);
        var refreshToken = tokensResponse.getRefreshToken().toString();
        var accessToken = tokensResponse.getAccessToken().toString();

        ResponseCookie refreshCookie = ResponseCookie.from("refreshToken", refreshToken)
                .httpOnly(true)
                .secure(true) // false for localhost, true for production HTTPS
//                .secure(false) // false for localhost, true for production HTTPS
                .path("/api/auth")
//                .path("/auth")
                .maxAge(jwtConfig.getRefreshTokenExpiration())
                .sameSite("Lax") //None for dev, Strict for prod
                .build();
        //must use withCredentials: true in axios to let browser receive+store the token
        httpResponse.addHeader(HttpHeaders.SET_COOKIE, refreshCookie.toString());

        ResponseCookie accessCookie = ResponseCookie.from("accessToken", accessToken)
                .httpOnly(true)
                .secure(true) // false for localhost, true for production HTTPS
//                .secure(false) // false for localhost, true for production HTTPS
                .path("/api") // /api/auth if axios prefix is /api
//                .path("/") // /api/auth if axios prefix is /api
                .maxAge(jwtConfig.getAccessTokenExpiration())
                .sameSite("Lax") //None for dev, Strict for prod
                .build();
        httpResponse.addHeader(HttpHeaders.SET_COOKIE, accessCookie.toString());

        var response = new LoginResponse();
        response.setName(tokensResponse.getAccessToken().getName());
        response.setUserRole(tokensResponse.getUserRole());

        return ResponseEntity.ok(response);
    }

    @PostMapping("/refresh")
    public ResponseEntity<Void> refresh(@CookieValue(value = "refreshToken") String refreshToken,
                                        HttpServletResponse httpResponse){
        Jwt accessToken = authService.refreshAccessToken(refreshToken);

        ResponseCookie accessCookie = ResponseCookie.from("accessToken", accessToken.toString())
                .httpOnly(true)
                .secure(true) // false for localhost, true for production HTTPS
//                .secure(false) // false for localhost, true for production HTTPS
                .path("/api") // /api/auth if axios prefix is /api
//                .path("/") // /api/auth if axios prefix is /api
                .maxAge(jwtConfig.getAccessTokenExpiration())
                .sameSite("Lax") //None for dev, Strict for prod
                .build();
        httpResponse.setHeader(HttpHeaders.SET_COOKIE, accessCookie.toString());
        return ResponseEntity.ok().build();
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(HttpServletResponse response){
        SecurityContextHolder.clearContext();
        ResponseCookie refreshCookie = ResponseCookie.from("refreshToken", "")
                .httpOnly(true)
                .secure(true) // false for localhost, true for production HTTPS
//                .secure(false) // false for localhost, true for production HTTPS
                .path("/api/auth")
//                .path("/auth")
                .maxAge(0)
                .sameSite("Lax") //None for dev, Strict for prod
                .build();
        response.addHeader(HttpHeaders.SET_COOKIE, refreshCookie.toString());

        ResponseCookie accessCookie = ResponseCookie.from("accessToken", "")
                .httpOnly(true)
                .secure(true) // false for localhost, true for production HTTPS
//                .secure(false) // false for localhost, true for production HTTPS
                .path("/api")
//                .path("/")
                .maxAge(0)
                .sameSite("Lax") //Lax for dev, Strict for prod
                .build();
        response.addHeader(HttpHeaders.SET_COOKIE, accessCookie.toString());

        return ResponseEntity.ok().build();
    }

    @GetMapping("/me")
    public ResponseEntity<LoginResponse> me(){
        var user = authService.getCurrentUser();
        if (user == null)
            return ResponseEntity.notFound().build();

        var response = new LoginResponse();
        response.setName(user.getName());
        response.setUserRole(user.getUserRole());

        return ResponseEntity.ok(response);
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<Void> handleBadCredentials(){
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
    }
}
