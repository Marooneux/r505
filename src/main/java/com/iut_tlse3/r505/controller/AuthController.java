package com.iut_tlse3.r505.controller;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.iut_tlse3.r505.security.JwtDTO;
import com.iut_tlse3.r505.security.TokenGenerator;

@Controller
@RequestMapping(path = "/auth")
public class AuthController {
    private final AuthenticationManager authenticationManager;
    private final TokenGenerator tokenGenerator;

    AuthController(AuthenticationManager authenticationManager, TokenGenerator tokenGenerator) {
        this.authenticationManager = authenticationManager;
        this.tokenGenerator = tokenGenerator;
    }

    @PostMapping(path = "/login")
    public @ResponseBody JwtDTO login(@RequestParam String username, @RequestParam String password) {
        // Lève une exception si les identifiants sont faux, ce qui donne une 401
        Authentication authentication = authenticationManager.authenticate(
                UsernamePasswordAuthenticationToken.unauthenticated(username, password));
        return new JwtDTO(tokenGenerator.generateToken(authentication.getName()));
    }
}
