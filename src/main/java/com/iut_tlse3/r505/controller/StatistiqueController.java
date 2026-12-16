package com.iut_tlse3.r505.controller;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.iut_tlse3.r505.model.enums.Resultat;
import com.iut_tlse3.r505.repository.RencontreRepository;

@Controller // This means that this class is a Controller
@RequestMapping(path = "/statistiques")
public class StatistiqueController {
    private final RencontreRepository rencontreRepository;

    StatistiqueController(RencontreRepository rencontreRepository) {
        this.rencontreRepository = rencontreRepository;
    }

    // Bilan des matchs joués (ceux qui ont un résultat)
    @GetMapping(path = "/equipe")
    public @ResponseBody Map<String, Object> getStatistiquesEquipe() {
        long victoires = rencontreRepository.countByResultat(Resultat.VICTOIRE);
        long defaites = rencontreRepository.countByResultat(Resultat.DEFAITE);
        long nuls = rencontreRepository.countByResultat(Resultat.MATCH_NUL);
        long total = victoires + defaites + nuls;

        // LinkedHashMap pour garder l'ordre des champs dans le JSON
        Map<String, Object> stats = new LinkedHashMap<>();
        stats.put("matchsJoues", total);
        stats.put("victoires", victoires);
        stats.put("defaites", defaites);
        stats.put("nuls", nuls);
        stats.put("pourcentageVictoires", total == 0 ? 0 : victoires * 100.0 / total);
        stats.put("pourcentageDefaites", total == 0 ? 0 : defaites * 100.0 / total);
        stats.put("pourcentageNuls", total == 0 ? 0 : nuls * 100.0 / total);
        return stats;
    }
}
