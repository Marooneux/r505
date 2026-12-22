package com.iut_tlse3.r505.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.iut_tlse3.r505.model.Equipe;
import com.iut_tlse3.r505.repository.EquipeRepository;

@Controller
@RequestMapping(path = "/equipes")
public class EquipeController {
    private final EquipeRepository equipeRepository;

    EquipeController(EquipeRepository equipeRepository) {
        this.equipeRepository = equipeRepository;
    }

    @PreAuthorize("hasRole('MODERATEUR')")
    @GetMapping(path = "/all")
    public @ResponseBody Iterable<Equipe> getAllEquipes() {
        return equipeRepository.findAll();
    }
}
