package com.iut_tlse3.r505.model;

import org.jspecify.annotations.Nullable;

import com.iut_tlse3.r505.model.enums.Role;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

// Un compte qui peut se connecter à l'application
@Entity // This tells Hibernate to make a table out of this class
public class Utilisateur {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private @Nullable Integer id;

    @Column(unique = true)
    private String username;

    // Mot de passe haché, jamais en clair
    private String password;

    @Enumerated(EnumType.STRING)
    private Role role;

    // Vide pour un modérateur
    @ManyToOne
    @JoinColumn(name = "equipe_id")
    private Equipe equipe;

    // Joueur lié au compte, vide pour un entraîneur
    @ManyToOne
    @JoinColumn(name = "joueur_id")
    private @Nullable Joueur joueur;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public Equipe getEquipe() {
        return equipe;
    }

    public void setEquipe(Equipe equipe) {
        this.equipe = equipe;
    }

    public Joueur getJoueur() {
        return joueur;
    }

    public void setJoueur(Joueur joueur) {
        this.joueur = joueur;
    }

}
