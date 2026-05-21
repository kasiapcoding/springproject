package com.example.springproject.security;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtFilter jwtFilter;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
                // Step 1 - disable CSRF (not needed for REST APIs)
                .csrf(csrf -> csrf.disable())

                // Step 2 - define which endpoints are public and which are protected
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/auth/login").permitAll()  // ← public!
                        .anyRequest().authenticated()                // ← everything else needs token!
                )

                // Step 3 - stateless session (no session, use JWT instead)
                .sessionManagement(session -> session
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )

                // Step 4 - add our JwtFilter before Spring's default filter
                .addFilterBefore(jwtFilter,
                        UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}