package com.iut_tlse3.r505.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.iut_tlse3.r505.model.Equipe;
import com.iut_tlse3.r505.model.Utilisateur;
import com.iut_tlse3.r505.model.enums.Role;
import com.iut_tlse3.r505.repository.EquipeRepository;
import com.iut_tlse3.r505.repository.UtilisateurRepository;

// Crée un premier compte au démarrage, sinon personne ne pourrait se connecter
@Component
public class CompteInitial implements CommandLineRunner {
    private final UtilisateurRepository utilisateurRepository;
    private final EquipeRepository equipeRepository;
    private final PasswordEncoder passwordEncoder;
    private final String username;
    private final String password;

    CompteInitial(UtilisateurRepository utilisateurRepository, EquipeRepository equipeRepository,
            PasswordEncoder passwordEncoder,
            @Value("${app.admin.username}") String username, @Value("${app.admin.password}") String password) {
        this.utilisateurRepository = utilisateurRepository;
        this.equipeRepository = equipeRepository;
        this.passwordEncoder = passwordEncoder;
        this.username = username;
        this.password = password;
    }

    @Override
    public void run(String... args) {
        if (utilisateurRepository.count() > 0)
            return;

        Equipe equipe = new Equipe();
        equipe.setNom("Mon équipe");
        equipeRepository.save(equipe);

        Utilisateur u = new Utilisateur();
        u.setEquipe(equipe);
        u.setUsername(username);
        u.setPassword(passwordEncoder.encode(password));
        u.setRole(Role.ENTRAINEUR);
        utilisateurRepository.save(u);
    }
}
