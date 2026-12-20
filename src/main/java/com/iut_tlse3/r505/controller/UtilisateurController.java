package com.iut_tlse3.r505.controller;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.iut_tlse3.r505.model.Utilisateur;
import com.iut_tlse3.r505.model.enums.Role;
import com.iut_tlse3.r505.repository.UtilisateurRepository;
import com.iut_tlse3.r505.security.AccesEquipe;

@Controller
@RequestMapping(path = "/utilisateurs")
public class UtilisateurController {
    private final UtilisateurRepository utilisateurRepository;
    private final PasswordEncoder passwordEncoder;
    private final AccesEquipe accesEquipe;

    UtilisateurController(UtilisateurRepository utilisateurRepository, PasswordEncoder passwordEncoder,
            AccesEquipe accesEquipe) {
        this.utilisateurRepository = utilisateurRepository;
        this.passwordEncoder = passwordEncoder;
        this.accesEquipe = accesEquipe;
    }

    @PostMapping(path = "/add")
    public @ResponseBody String addNewUtilisateur(
            @RequestParam String username,
            @RequestParam String password,
            @RequestParam Role role) {

        if (username.isBlank() || password.isBlank())
            return "Nom d'utilisateur et mot de passe obligatoires";
        if (utilisateurRepository.existsByUsername(username))
            return "Nom d'utilisateur déjà utilisé";

        Utilisateur u = new Utilisateur();
        u.setUsername(username);
        u.setPassword(passwordEncoder.encode(password));
        u.setRole(role);
        u.setEquipe(accesEquipe.getEquipe());
        utilisateurRepository.save(u);
        return "Saved";
    }
}
