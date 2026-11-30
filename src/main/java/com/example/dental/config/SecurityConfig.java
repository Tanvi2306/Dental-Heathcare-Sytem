// package com.example.dental.config;

// import org.springframework.context.annotation.Bean;
// import org.springframework.context.annotation.Configuration;
// import org.springframework.security.config.Customizer;
// import org.springframework.security.config.annotation.web.builders.HttpSecurity;
// import org.springframework.security.web.SecurityFilterChain;

// @Configuration
// public class SecurityConfig {

//     @Bean
//     public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
//         http
//             .csrf(csrf -> csrf.disable())
//             .cors(Customizer.withDefaults())
//             .authorizeHttpRequests(auth -> auth
//                 // ✅ Allow registration and login for dentists and admins
//                 .requestMatchers(
//                     "/dentists/register",
//                     "/dentists/login",
//                     "/admin/register",
//                     "/admin/login",
//                     "/auth/**",
//                     "/api/appointments/"
//                 ).permitAll()
//                 // ✅ Allow public access for static and test endpoints if any
//                 .requestMatchers("/public/**").permitAll()
//                 // ✅ Everything else requires authentication
//                 .anyRequest().authenticated()
//             );

//         return http.build();
//     }
// }
