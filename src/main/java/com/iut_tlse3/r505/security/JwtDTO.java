package com.iut_tlse3.r505.security;

public record JwtDTO(String accessToken, String tokenType) {

    public JwtDTO(String accessToken) {
        this(accessToken, "Bearer");
    }
}
