//package com.bidhub.config;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.web.SecurityFilterChain;
//
//@Configuration
//public class SecurityConfig {
//
//    @Bean
//    public SecurityFilterChain filterChain(HttpSecurity http)
//            throws Exception {
//
//        System.out.println("SecurityConfig Loaded");
//
//        http
//            .csrf(csrf -> csrf.disable())
//            .formLogin(form -> form.disable())
//            .httpBasic(httpBasic -> httpBasic.disable())
//            .authorizeHttpRequests(auth -> auth
//                .requestMatchers("/api/auth/**").permitAll()
//                .anyRequest().permitAll()
//            );
//
//        return http.build();
//    }
//}