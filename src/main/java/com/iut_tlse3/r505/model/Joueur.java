package com.iut_tlse3.r505.model;

import java.time.LocalDate;

import org.jspecify.annotations.Nullable;

import com.iut_tlse3.r505.model.enums.PositionPreferee;
import com.iut_tlse3.r505.model.enums.Status;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

@Entity // This tells Hibernate to make a table out of this class
public class Joueur {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private @Nullable Integer id;

    private String licence;
    private String nom;
    private String prenom;
    private LocalDate dateNaissance;
    private int taille;
    private float poids;
    
    @Enumerated(EnumType.STRING)
    private Status status;

    @Enumerated(EnumType.STRING)
    private PositionPreferee positionPreferee;
    

    @ManyToOne
    @JoinColumn(name = "equipe_id")
    private Equipe equipe;

    public Integer getId() {
        return id;
    }

    public String getLicence() {
        return licence;
    }

    public void setLicence(String licence) {
        this.licence = licence;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public LocalDate getDateNaissance() {
        return dateNaissance;
    }

    public void setDateNaissance(LocalDate dateNaissance) {
        this.dateNaissance = dateNaissance;
    }

    public int getTaille() {
        return taille;
    }

    public void setTaille(int taille) {
        this.taille = taille;
    }

    public float getPoids() {
        return poids;
    }

    public void setPoids(float poids) {
        this.poids = poids;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public PositionPreferee getPositionPreferee() {
        return positionPreferee;
    }

    public void setPositionPreferee(PositionPreferee positionPreferee) {
        this.positionPreferee = positionPreferee;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Equipe getEquipe() {
        return equipe;
    }

    public void setEquipe(Equipe equipe) {
        this.equipe = equipe;
    }

}
