package com.doctor_service.config;

import com.doctor_service.security.GatewayHeaderFilter;
import org.springframework.http.HttpMethod;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig {

//    private final HeaderAuthenticationFilter headerAuthenticationFilter;
    @Autowired
    private  final  GatewayHeaderFilter gatewayHeaderFilter;


    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())

                .formLogin(form -> form.disable())

                .httpBasic(basic -> basic.disable())

                .sessionManagement(session ->
                        session.sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS
                        )
                )

                .authorizeHttpRequests(auth -> auth
                        // Public APIs
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/doctors/public",
                                "/api/doctors/public/**"
                        ).permitAll()
                        // All other APIs require authentication
                        .anyRequest().authenticated()

                )

                .addFilterBefore(
                        gatewayHeaderFilter,
                        org.springframework.security.web.authentication.
                                UsernamePasswordAuthenticationFilter.class
                );



        return http.build();
    }
}