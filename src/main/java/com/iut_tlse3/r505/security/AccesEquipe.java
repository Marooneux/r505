package com.iut_tlse3.r505.security;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import com.iut_tlse3.r505.model.Equipe;
import com.iut_tlse3.r505.model.Utilisateur;
import com.iut_tlse3.r505.repository.UtilisateurRepository;

// Empêche un utilisateur d'accéder à une autre équipe que la sienne
@Component
public class AccesEquipe {
    private final UtilisateurRepository utilisateurRepository;

    AccesEquipe(UtilisateurRepository utilisateurRepository) {
        this.utilisateurRepository = utilisateurRepository;
    }

    // Équipe de l'utilisateur connecté
    public Equipe getEquipe() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return utilisateurRepository.findByUsername(username).map(Utilisateur::getEquipe).orElse(null);
    }

    // Lève une exception, ce qui donne une 403, si ce n'est pas l'équipe de l'utilisateur connecté
    public void verifier(Equipe equipe) {
        Equipe monEquipe = getEquipe();
        if (monEquipe == null || equipe == null || !monEquipe.getId().equals(equipe.getId()))
            throw new AccessDeniedException("Cette équipe n'est pas la vôtre");
    }
}
