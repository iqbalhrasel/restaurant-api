package com.pxc.restaurant_api.auth;

import com.pxc.restaurant_api.auth.jwt.JwtAuthFilter;
import com.pxc.restaurant_api.users.UserRole;
import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

@AllArgsConstructor
@EnableWebSecurity
@Configuration
public class SecurityConfig {
    private final UserDetailsService userDetailsService;
    private final JwtAuthFilter jwtAuthFilter;

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedOrigins(List.of("https://www.dearfood.app", "https://dearfood.app"));
//        configuration.setAllowedOrigins(List.of("http://localhost:5173"));
        configuration.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE"));
        configuration.setAllowedHeaders(List.of("*"));
        configuration.setAllowCredentials(true);
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.cors(c ->
                c.configurationSource(corsConfigurationSource()));
        http.csrf(c -> c.disable());
        http.sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));

        http.authorizeHttpRequests(c -> c
                        .requestMatchers("/users/register").permitAll()
                        .requestMatchers("/users/admin", "/users/admin/**").hasRole(UserRole.ADMIN.name())
                        .requestMatchers("/auth/login", "/auth/refresh", "/auth/logout").permitAll()
                        .requestMatchers("/charges").permitAll()
                        .requestMatchers("/charges/admin", "/charges/admin/**").hasRole(UserRole.ADMIN.name())
                        .requestMatchers("/categories").permitAll()
                        .requestMatchers("/categories/admin", "/categories/admin/**").hasRole(UserRole.ADMIN.name())
                        .requestMatchers("/orders/check", "/orders/guest").permitAll()
                        .requestMatchers("/orders/admin", "/orders/admin/**").hasRole(UserRole.ADMIN.name())
                        .requestMatchers("/orders/kitchen", "/orders/kitchen/**").hasAnyRole(UserRole.ADMIN.name(), UserRole.STAFF.name())
                        .requestMatchers("/ws/**").hasAnyRole(UserRole.ADMIN.name(), UserRole.STAFF.name())
                        .requestMatchers("/images/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/products").permitAll()
                        .requestMatchers("/products/admin", "/products/admin/**").hasRole(UserRole.ADMIN.name())
                        .requestMatchers("/banners/admin", "/banners/admin/**").hasRole(UserRole.ADMIN.name())
                        .requestMatchers("/banners").permitAll()
                        .requestMatchers("/locations").permitAll()
                        .requestMatchers("/locations/admin", "/locations/admin/**").hasRole(UserRole.ADMIN.name())
                        .anyRequest().authenticated()
                );

        http.addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

//        http.exceptionHandling(c -> {
//            c.authenticationEntryPoint(new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED));
//            c.accessDeniedHandler(((request, response, accessDeniedException) ->
//                    response.setStatus(HttpStatus.FORBIDDEN.value())));
//        });
        return http.build();
    }

    @Bean
    public AuthenticationProvider authProvider(){
        var provider = new DaoAuthenticationProvider(userDetailsService);
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
        return configuration.getAuthenticationManager();
    }
}
