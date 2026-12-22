package com.iut_tlse3.r505.model;

import java.time.LocalDate;

import org.jspecify.annotations.Nullable;

import com.iut_tlse3.r505.model.enums.Resultat;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity // This tells Hibernate to make a table out of this class
public class Rencontre {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private @Nullable Integer id;

    private LocalDate dateRencontre;
    private String nomEquipeAdverse;
    private Boolean domicile;
    private String lieuRencontre;

    @Enumerated(EnumType.STRING)
    private Resultat resultat;

    // Vrai quand la feuille de match est complète et validée
    private boolean feuilleValidee;

    @ManyToOne
    @JoinColumn(name = "equipe_id")
    private Equipe equipe;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public LocalDate getDateRencontre() {
        return dateRencontre;
    }

    public void setDateRencontre(LocalDate dateRencontre) {
        this.dateRencontre = dateRencontre;
    }

    public String getNomEquipeAdverse() {
        return nomEquipeAdverse;
    }

    public void setNomEquipeAdverse(String nomEquipeAdverse) {
        this.nomEquipeAdverse = nomEquipeAdverse;
    }

    public Boolean getDomicile() {
        return domicile;
    }

    public void setDomicile(Boolean domicile) {
        this.domicile = domicile;
    }

    public Resultat getResultat() {
        return resultat;
    }

    public void setResultat(Resultat resultat) {
        this.resultat = resultat;
    }

    public boolean isFeuilleValidee() {
        return feuilleValidee;
    }

    public void setFeuilleValidee(boolean feuilleValidee) {
        this.feuilleValidee = feuilleValidee;
    }

    public String getLieuRencontre() {
        return lieuRencontre;
    }

    public void setLieuRencontre(String lieuRencontre) {
        this.lieuRencontre = lieuRencontre;
    }

    public Equipe getEquipe() {
        return equipe;
    }

    public void setEquipe(Equipe equipe) {
        this.equipe = equipe;
    }

}
