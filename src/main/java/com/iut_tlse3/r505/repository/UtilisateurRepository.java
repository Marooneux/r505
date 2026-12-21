package com.iut_tlse3.r505.repository;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;

import com.iut_tlse3.r505.model.Utilisateur;

public interface UtilisateurRepository extends CrudRepository<Utilisateur, Integer> {

    Optional<Utilisateur> findByUsername(String username);

    boolean existsByUsername(String username);

    Iterable<Utilisateur> findByJoueurId(Integer joueurId);

    boolean existsByUsernameAndJoueurId(String username, Integer joueurId);
}
