package com.iut_tlse3.r505.model;

import java.time.LocalDate;

import org.jspecify.annotations.Nullable;

import com.iut_tlse3.r505.model.enums.Resultat;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

@Entity // This tells Hibernate to make a table out of this class
public class Match {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private @Nullable Integer id;

    private LocalDate dateMatch;
    private String nomEquipeAdverse;
    private Boolean domicile;
    private Resultat resultat;
    private String lieuMatch;


    
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public LocalDate getDateMatch() {
        return dateMatch;
    }
    public void setDateMatch(LocalDate dateMatch) {
        this.dateMatch = dateMatch;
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
    public String getLieuMatch() {
        return lieuMatch;
    }
    public void setLieuMatch(String lieuMatch) {
        this.lieuMatch = lieuMatch;
    }
    

}