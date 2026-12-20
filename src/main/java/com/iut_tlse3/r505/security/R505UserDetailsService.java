package com.iut_tlse3.r505.security;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.iut_tlse3.r505.model.Utilisateur;
import com.iut_tlse3.r505.repository.UtilisateurRepository;

// Indique à Spring Security où trouver les utilisateurs
@Service
public class R505UserDetailsService implements UserDetailsService {
    private final UtilisateurRepository utilisateurRepository;

    R505UserDetailsService(UtilisateurRepository utilisateurRepository) {
        this.utilisateurRepository = utilisateurRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) {
        Utilisateur u = utilisateurRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Utilisateur introuvable"));

        return User.withUsername(u.getUsername())
                .password(u.getPassword())
                .roles(u.getRole().name())
                .build();
    }
}
