package com.iut_tlse3.r505.repository;

import org.springframework.data.repository.CrudRepository;

import com.iut_tlse3.r505.model.Commentaire;

// This will be AUTO IMPLEMENTED by Spring into a Bean called Repository
// CRUD refers Create, Read, Update, Delete

public interface CommentaireRepository extends CrudRepository<Commentaire, Integer> {

    // Requête générée par Spring à partir du nom de la méthode
    Iterable<Commentaire> findByJoueurId(Integer joueurId);

    Iterable<Commentaire> findByJoueurEquipeId(Integer equipeId);
}