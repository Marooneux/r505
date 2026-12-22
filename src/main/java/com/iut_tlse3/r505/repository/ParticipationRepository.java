package com.iut_tlse3.r505.repository;

import org.springframework.data.repository.CrudRepository;

import com.iut_tlse3.r505.model.Participation;
import com.iut_tlse3.r505.model.enums.PositionPreferee;

// This will be AUTO IMPLEMENTED by Spring into a Bean called Repository
// CRUD refers Create, Read, Update, Delete

public interface ParticipationRepository extends CrudRepository<Participation, Integer> {

    // Requête générée par Spring à partir du nom de la méthode
    Iterable<Participation> findByRencontreId(Integer rencontreId);

    Iterable<Participation> findByJoueurId(Integer joueurId);

    boolean existsByRencontreIdAndPosteAndTitulaireTrue(Integer rencontreId, PositionPreferee poste);

    boolean existsByJoueurIdAndRencontreId(Integer joueurId, Integer rencontreId);
}
