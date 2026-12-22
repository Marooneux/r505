package com.iut_tlse3.r505.controller;

import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.server.ResponseStatusException;

import com.iut_tlse3.r505.model.Equipe;
import com.iut_tlse3.r505.model.Utilisateur;
import com.iut_tlse3.r505.model.enums.Role;
import com.iut_tlse3.r505.repository.EquipeRepository;
import com.iut_tlse3.r505.repository.UtilisateurRepository;
import com.iut_tlse3.r505.security.JwtDTO;
import com.iut_tlse3.r505.security.TokenGenerator;

@Controller
@RequestMapping(path = "/auth")
public class AuthController {
    private final AuthenticationManager authenticationManager;
    private final TokenGenerator tokenGenerator;
    private final UtilisateurRepository utilisateurRepository;
    private final EquipeRepository equipeRepository;
    private final PasswordEncoder passwordEncoder;

    AuthController(AuthenticationManager authenticationManager, TokenGenerator tokenGenerator,
            UtilisateurRepository utilisateurRepository, EquipeRepository equipeRepository,
            PasswordEncoder passwordEncoder) {
        this.authenticationManager = authenticationManager;
        this.tokenGenerator = tokenGenerator;
        this.utilisateurRepository = utilisateurRepository;
        this.equipeRepository = equipeRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Crée un compte entraîneur et son équipe
    @PostMapping(path = "/inscription")
    public @ResponseBody String inscription(
            @RequestParam String username,
            @RequestParam String password,
            @RequestParam String nomEquipe) {

        if (username.isBlank() || password.isBlank() || nomEquipe.isBlank())
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Nom d'utilisateur, mot de passe et nom d'équipe obligatoires");
        if (utilisateurRepository.existsByUsername(username))
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Nom d'utilisateur déjà utilisé");

        Equipe equipe = new Equipe();
        equipe.setNom(nomEquipe);
        equipeRepository.save(equipe);

        Utilisateur u = new Utilisateur();
        u.setUsername(username);
        u.setPassword(passwordEncoder.encode(password));
        u.setRole(Role.ENTRAINEUR);
        u.setEquipe(equipe);
        utilisateurRepository.save(u);
        return "Saved";
    }

    @PostMapping(path = "/login")
    public @ResponseBody JwtDTO login(@RequestParam String username, @RequestParam String password) {
        // Lève une exception si les identifiants sont faux, ce qui donne une 401
        Authentication authentication = authenticationManager.authenticate(
                UsernamePasswordAuthenticationToken.unauthenticated(username, password));
        return new JwtDTO(tokenGenerator.generateToken(authentication.getName()));
    }
}
