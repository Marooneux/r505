package com.iut_tlse3.r505.controller;

import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.server.ResponseStatusException;

import com.iut_tlse3.r505.model.Joueur;
import com.iut_tlse3.r505.model.Utilisateur;
import com.iut_tlse3.r505.model.enums.Role;
import com.iut_tlse3.r505.repository.JoueurRepository;
import com.iut_tlse3.r505.repository.UtilisateurRepository;
import com.iut_tlse3.r505.security.AccesEquipe;

@Controller
@RequestMapping(path = "/utilisateurs")
public class UtilisateurController {
    private final UtilisateurRepository utilisateurRepository;
    private final JoueurRepository joueurRepository;
    private final PasswordEncoder passwordEncoder;
    private final AccesEquipe accesEquipe;

    UtilisateurController(UtilisateurRepository utilisateurRepository, JoueurRepository joueurRepository,
            PasswordEncoder passwordEncoder, AccesEquipe accesEquipe) {
        this.utilisateurRepository = utilisateurRepository;
        this.joueurRepository = joueurRepository;
        this.passwordEncoder = passwordEncoder;
        this.accesEquipe = accesEquipe;
    }

    @PreAuthorize("hasRole('ENTRAINEUR')")
    @PostMapping(path = "/add")
    public @ResponseBody String addNewUtilisateur(
            @RequestParam String username,
            @RequestParam String password,
            @RequestParam Role role,
            @RequestParam(required = false) Integer joueurId,
            @RequestParam(required = false) Integer equipeId) {

        if (username.isBlank() || password.isBlank())
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Nom d'utilisateur et mot de passe obligatoires");
        if (utilisateurRepository.existsByUsername(username))
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Nom d'utilisateur déjà utilisé");

        Utilisateur u = new Utilisateur();
        u.setUsername(username);
        u.setPassword(passwordEncoder.encode(password));
        u.setRole(role);

        if (role == Role.MODERATEUR && !accesEquipe.estModerateur())
            throw new AccessDeniedException("Seul un modérateur peut créer un modérateur");
        if (role == Role.ENTRAINEUR)
            u.setEquipe(accesEquipe.choisirObligatoire(equipeId));

        // Le compte d'un joueur doit être lié à sa fiche
        if (role == Role.JOUEUR) {
            if (joueurId == null)
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "joueurId obligatoire pour un joueur");
            Optional<Joueur> joueur = joueurRepository.findById(joueurId);
            if (joueur.isEmpty())
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Joueur introuvable");
            accesEquipe.verifier(joueur.get().getEquipe());
            u.setJoueur(joueur.get());
            u.setEquipe(joueur.get().getEquipe());
        }
        utilisateurRepository.save(u);
        return "Saved";
    }
}
