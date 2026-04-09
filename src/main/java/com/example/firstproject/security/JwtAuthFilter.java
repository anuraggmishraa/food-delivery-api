package com.example.firstproject.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;
import java.util.List;

public class JwtAuthFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        String authHeader = request.getHeader("Authorization");

        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String token = authHeader.substring(7);
            String username = JwtUtil.validateTokenAndGetUsername(token);

            if (username != null) {
                String role = JwtUtil.extractRole(token);

                UsernamePasswordAuthenticationToken auth;

                if (role != null && !role.isEmpty()) {
                    SimpleGrantedAuthority authority = new SimpleGrantedAuthority(role);
                    auth = new UsernamePasswordAuthenticationToken(
                            username, null, List.of(authority));
                } else {
                    auth = new UsernamePasswordAuthenticationToken(
                            username, null, List.of());
                }

                SecurityContextHolder.getContext().setAuthentication(auth);
            }
        }

        filterChain.doFilter(request, response);
    }
}