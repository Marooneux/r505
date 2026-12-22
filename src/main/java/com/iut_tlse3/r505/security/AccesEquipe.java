package com.iut_tlse3.r505.security;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import com.iut_tlse3.r505.model.Equipe;
import com.iut_tlse3.r505.model.Utilisateur;
import com.iut_tlse3.r505.model.enums.Role;
import com.iut_tlse3.r505.repository.EquipeRepository;
import com.iut_tlse3.r505.repository.UtilisateurRepository;

// Empêche un utilisateur d'accéder à une autre équipe que la sienne, sauf un modérateur
@Component
public class AccesEquipe {
    private final UtilisateurRepository utilisateurRepository;
    private final EquipeRepository equipeRepository;

    AccesEquipe(UtilisateurRepository utilisateurRepository, EquipeRepository equipeRepository) {
        this.utilisateurRepository = utilisateurRepository;
        this.equipeRepository = equipeRepository;
    }

    private Utilisateur getUtilisateur() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication instanceof AnonymousAuthenticationToken)
            return null;
        return utilisateurRepository.findByUsername(authentication.getName()).orElse(null);
    }

    public boolean estModerateur() {
        Utilisateur u = getUtilisateur();
        return u != null && u.getRole() == Role.MODERATEUR;
    }

    // Équipe de l'utilisateur connecté, null pour un modérateur ou un visiteur
    public Equipe getEquipe() {
        Utilisateur u = getUtilisateur();
        return u == null ? null : u.getEquipe();
    }

    // Lève une exception, ce qui donne une 403, si l'utilisateur connecté n'a pas accès à l'équipe
    public void verifier(Equipe equipe) {
        if (estModerateur())
            return;
        Equipe monEquipe = getEquipe();
        if (monEquipe == null || equipe == null || !monEquipe.getId().equals(equipe.getId()))
            throw new AccessDeniedException("Cette équipe n'est pas la vôtre");
    }

    // Équipe demandée, ou celle de l'utilisateur connecté. Null si un modérateur n'en a pas choisi
    public Equipe choisir(Integer equipeId) {
        if (equipeId == null && estModerateur())
            return null;
        Equipe equipe = getEquipe();
        if (equipeId != null)
            equipe = equipeRepository.findById(equipeId)
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Équipe introuvable"));
        verifier(equipe);
        return equipe;
    }

    // Comme choisir, mais un modérateur doit préciser l'équipe
    public Equipe choisirObligatoire(Integer equipeId) {
        Equipe equipe = choisir(equipeId);
        if (equipe == null)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "equipeId obligatoire pour un modérateur");
        return equipe;
    }
}
