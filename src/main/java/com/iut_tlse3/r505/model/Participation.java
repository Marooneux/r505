package com.iut_tlse3.r505.model;

import org.jspecify.annotations.Nullable;

import com.iut_tlse3.r505.model.enums.PositionPreferee;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

// Une ligne de la feuille de match : un joueur sélectionné pour une rencontre
@Entity // This tells Hibernate to make a table out of this class
public class Participation {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private @Nullable Integer id;

    @ManyToOne
    @JoinColumn(name = "joueur_id")
    private Joueur joueur;

    @ManyToOne
    @JoinColumn(name = "rencontre_id")
    private Rencontre rencontre;

    private Boolean titulaire;

    @Enumerated(EnumType.STRING)
    private PositionPreferee poste;

    // Note donnée après le match, vide tant qu'elle n'est pas saisie
    private @Nullable Integer note;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Joueur getJoueur() {
        return joueur;
    }

    public void setJoueur(Joueur joueur) {
        this.joueur = joueur;
    }

    public Rencontre getRencontre() {
        return rencontre;
    }

    public void setRencontre(Rencontre rencontre) {
        this.rencontre = rencontre;
    }

    public Boolean getTitulaire() {
        return titulaire;
    }

    public void setTitulaire(Boolean titulaire) {
        this.titulaire = titulaire;
    }

    public PositionPreferee getPoste() {
        return poste;
    }

    public void setPoste(PositionPreferee poste) {
        this.poste = poste;
    }

    public Integer getNote() {
        return note;
    }

    public void setNote(Integer note) {
        this.note = note;
    }

}
