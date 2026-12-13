package com.iut_tlse3.r505.repository;

import org.springframework.data.repository.CrudRepository;

import com.iut_tlse3.r505.model.Participation;

// This will be AUTO IMPLEMENTED by Spring into a Bean called Repository
// CRUD refers Create, Read, Update, Delete

public interface ParticipationRepository extends CrudRepository<Participation, Integer> {

}
