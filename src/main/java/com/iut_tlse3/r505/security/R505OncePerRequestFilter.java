package com.iut_tlse3.r505.security;

import java.io.IOException;

import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// Lit le token du header Authorization et connecte l'utilisateur le temps de la requête
@Component
public class R505OncePerRequestFilter extends OncePerRequestFilter {
    private final TokenValidator tokenValidator;
    private final R505UserDetailsService userDetailsService;

    R505OncePerRequestFilter(TokenValidator tokenValidator, R505UserDetailsService userDetailsService) {
        this.tokenValidator = tokenValidator;
        this.userDetailsService = userDetailsService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws ServletException, IOException {
        String header = request.getHeader(HttpHeaders.AUTHORIZATION);

        if (header != null && header.startsWith("Bearer ")) {
            try {
                String username = tokenValidator.getUsername(header.substring(7));
                UserDetails user = userDetailsService.loadUserByUsername(username);

                SecurityContext context = SecurityContextHolder.createEmptyContext();
                context.setAuthentication(
                        UsernamePasswordAuthenticationToken.authenticated(user, null, user.getAuthorities()));
                SecurityContextHolder.setContext(context);
            } catch (JwtException | UsernameNotFoundException e) {
                // Token invalide : la requête continue sans utilisateur, donc 401 si la route est protégée
            }
        }
        chain.doFilter(request, response);
    }
}
