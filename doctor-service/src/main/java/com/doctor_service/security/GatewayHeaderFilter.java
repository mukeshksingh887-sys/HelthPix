package com.doctor_service.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Slf4j
@Component
public class GatewayHeaderFilter
        extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        String path = request.getServletPath();

        // Skip authentication for public Doctor GET APIs
        if ("GET".equalsIgnoreCase(request.getMethod()) &&
                (path.equals("/api/doctors/public") ||
                        path.startsWith("/api/doctors/public/"))) {

            filterChain.doFilter(request, response);
            return;
        }


        log.info("request header {}",request);
        String userId = request.getHeader("X-User-Id");
        log.info("in doctor userId  :::: {}", userId);

        String email = request.getHeader("X-EMAIL");
        log.info(" in docter email :::: {}", email);

        String role = request.getHeader("X-ROLE");
        log.info(" in docter role ::::{}", role);

        if (userId == null || role == null || userId.isBlank() || role.isBlank()) {

            response.setStatus(
                    HttpServletResponse.SC_UNAUTHORIZED);
            response.setContentType("application/json");
            return;
        }


        UserPrincipal principal =
                new UserPrincipal(
                        Long.valueOf(userId),
                        email,
                        role);

        UsernamePasswordAuthenticationToken auth =
                new UsernamePasswordAuthenticationToken(
                        principal,
                        null,
                        List.of(
                                new SimpleGrantedAuthority(
                                        "ROLE_" + role)));

        SecurityContextHolder
                .getContext()
                .setAuthentication(auth);

        filterChain.doFilter(
                request,
                response);
    }


}
