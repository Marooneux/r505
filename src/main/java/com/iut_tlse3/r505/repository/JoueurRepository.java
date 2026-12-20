package com.iut_tlse3.r505.repository;

import org.springframework.data.repository.CrudRepository;

import com.iut_tlse3.r505.model.Joueur;

// This will be AUTO IMPLEMENTED by Spring into a Bean called userRepository
// CRUD refers Create, Read, Update, Delete

public interface JoueurRepository extends CrudRepository<Joueur, Integer> {

    boolean existsByLicence(String licence);

    Iterable<Joueur> findByEquipeId(Integer equipeId);
}