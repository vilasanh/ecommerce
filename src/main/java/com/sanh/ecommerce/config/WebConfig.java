package com.sanh.ecommerce.config;

import com.sanh.ecommerce.service.UserDetailsServiceImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableMethodSecurity
public class WebConfig {
    private  final AuthTokenFilter authenticationJwtTokenFilter;


    private final UserDetailsServiceImpl userDetailsService;
    private final AuthEntryPointJwt unauthorizedHandler;



    public WebConfig(AuthTokenFilter authenticationJwtTokenFilter, UserDetailsServiceImpl userDetailsService, AuthEntryPointJwt unauthorizedHandler) {
        this.authenticationJwtTokenFilter = authenticationJwtTokenFilter;
        this.userDetailsService = userDetailsService;
        this.unauthorizedHandler = unauthorizedHandler;
    }


    // Bean สำหรับ JWT Authentication Filter

    // Bean สำหรับ Password Encoder (ใช้ BCrypt)
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // Bean สำหรับ DaoAuthenticationProvider ที่ใช้ UserDetailsService และ PasswordEncoder
    @Bean
    public DaoAuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();

        authProvider.setUserDetailsService(userDetailsService);
        authProvider.setPasswordEncoder(passwordEncoder());

        return authProvider;
    }

    // Bean สำหรับ AuthenticationManager
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
        return authConfig.getAuthenticationManager();
    }

    // กำหนด Security Filter Chain
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.csrf(AbstractHttpConfigurer::disable) // อัปเดตการตั้งค่า CSRF
                .cors(AbstractHttpConfigurer::disable) // อัปเดตการตั้งค่า CORS
                //.exceptionHandling(exception -> exception.authenticationEntryPoint(unauthorizedHandler))
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/user/**","/error").permitAll() // ใช้ requestMatchers แทน antMatchers
                        .requestMatchers("/api/test/**").permitAll()
                        //.requestMatchers("/api/products/**").permitAll()
                        .requestMatchers("/api/purchases**","/api/orders").permitAll()//.hasAnyRole("USER", "MODERATOR", "ADMIN")
                        .requestMatchers("/api/category/**").hasAnyAuthority("USER",  "ADMIN")
                        .requestMatchers("/api/products/**").hasAnyAuthority("USER",  "ADMIN")
                        .requestMatchers("/api/payments/**").hasAnyAuthority("USER",  "ADMIN")
                        .anyRequest().authenticated()
                );

        http.authenticationProvider(authenticationProvider());
        http.addFilterBefore(authenticationJwtTokenFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}
