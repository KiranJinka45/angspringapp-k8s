package com.AngSpringCrudEmpApp.corsConfig;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;


@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf().disable() // disable CSRF for testing
            .authorizeHttpRequests()
                .requestMatchers("/api/**").permitAll() // allow all API endpoints
                .anyRequest().authenticated()
            .and()
            .formLogin().disable(); // disable login page redirect
        return http.build();
    }
}