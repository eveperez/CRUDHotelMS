package com.mx.Gateway.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
            .csrf(csrf -> csrf.disable())
            
            // CONFIGURACION CORS EN SPRING SECURITY
            .cors(cors -> cors.configurationSource(request -> {
                var config = new org.springframework.web.cors.CorsConfiguration();
                config.addAllowedOrigin("http://localhost:4200");
                config.addAllowedMethod("GET");
                config.addAllowedMethod("POST");
                config.addAllowedMethod("PUT");
                config.addAllowedMethod("DELETE");
                config.addAllowedMethod("OPTIONS");
                config.addAllowedHeader("*");
                config.setAllowCredentials(true);
                config.setMaxAge(3600L);
                return config;
            }))

            .authorizeHttpRequests(auth -> auth
                // Permitir preflight SIN autenticación
                .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                
                .requestMatchers(HttpMethod.POST, "/huespedes/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.PUT, "/huespedes/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.DELETE, "/huespedes/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.POST, "/habitaciones/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.PUT, "/habitaciones/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.DELETE, "/habitaciones/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.POST, "/reservaciones/**").hasAnyRole("USER", "ADMIN")
                .requestMatchers(HttpMethod.PUT, "/reservaciones/**").hasAnyRole("USER", "ADMIN")
                .requestMatchers(HttpMethod.DELETE, "/reservaciones/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.GET, "/**").permitAll()
                .anyRequest().authenticated()
            )
            .httpBasic(Customizer.withDefaults())
            .build();
    }

    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}