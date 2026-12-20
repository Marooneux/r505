package com.iut_tlse3.r505.repository;

import org.springframework.data.repository.CrudRepository;

import com.iut_tlse3.r505.model.Rencontre;
import com.iut_tlse3.r505.model.enums.Resultat;

// This will be AUTO IMPLEMENTED by Spring into a Bean called userRepository
// CRUD refers Create, Read, Update, Delete

public interface RencontreRepository extends CrudRepository<Rencontre, Integer> {

    Iterable<Rencontre> findByEquipeId(Integer equipeId);

    long countByEquipeIdAndResultat(Integer equipeId, Resultat resultat);
}