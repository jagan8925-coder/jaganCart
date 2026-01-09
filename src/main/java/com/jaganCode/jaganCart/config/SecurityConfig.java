package com.jaganCode.jaganCart.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/**").permitAll()
                        .anyRequest().authenticated()
                )
                .csrf(csrf -> csrf.disable()); // disable CSRF for API clients like Postman
        //CSRF (Cross-Site Request Forgery) is a security attack where a malicious website tricks a user’s browser into making an unwanted request to another website where the user is already logged in.
        return http.build();
    }
}
