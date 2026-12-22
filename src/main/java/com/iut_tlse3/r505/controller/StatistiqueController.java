package com.iut_tlse3.r505.controller;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.server.ResponseStatusException;

import com.iut_tlse3.r505.model.Joueur;
import com.iut_tlse3.r505.model.Participation;
import com.iut_tlse3.r505.model.enums.Resultat;
import com.iut_tlse3.r505.repository.JoueurRepository;
import com.iut_tlse3.r505.repository.ParticipationRepository;
import com.iut_tlse3.r505.repository.RencontreRepository;
import com.iut_tlse3.r505.security.AccesEquipe;

@Controller // This means that this class is a Controller
@RequestMapping(path = "/statistiques")
public class StatistiqueController {
    private final RencontreRepository rencontreRepository;
    private final JoueurRepository joueurRepository;
    private final ParticipationRepository participationRepository;
    private final AccesEquipe accesEquipe;

    StatistiqueController(RencontreRepository rencontreRepository, JoueurRepository joueurRepository,
            ParticipationRepository participationRepository, AccesEquipe accesEquipe) {
        this.rencontreRepository = rencontreRepository;
        this.joueurRepository = joueurRepository;
        this.participationRepository = participationRepository;
        this.accesEquipe = accesEquipe;
    }

    // Bilan des matchs joués (ceux qui ont un résultat)
    @GetMapping(path = "/equipe")
    public @ResponseBody Map<String, Object> getStatistiquesEquipe(
            @RequestParam(required = false) Integer equipeId) {
        int id = accesEquipe.choisirObligatoire(equipeId).getId();
        long victoires = rencontreRepository.countByEquipeIdAndResultat(id, Resultat.VICTOIRE);
        long defaites = rencontreRepository.countByEquipeIdAndResultat(id, Resultat.DEFAITE);
        long nuls = rencontreRepository.countByEquipeIdAndResultat(id, Resultat.MATCH_NUL);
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

    // Un joueur ne peut voir que ses propres statistiques
    @PreAuthorize("hasRole('ENTRAINEUR') or @utilisateurRepository.existsByUsernameAndJoueurId(authentication.name, #joueurId)")
    @GetMapping(path = "/joueur")
    public @ResponseBody Object getStatistiquesJoueur(@RequestParam int joueurId) {
        Optional<Joueur> joueur = joueurRepository.findById(joueurId);
        if (joueur.isEmpty())
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Joueur introuvable");
        accesEquipe.verifier(joueur.get().getEquipe());

        int selections = 0;
        int titularisations = 0;
        int matchsAvecResultat = 0;
        int victoires = 0;
        int nbNotes = 0;
        int sommeNotes = 0;

        for (Participation p : participationRepository.findByJoueurId(joueurId)) {
            selections++;
            if (Boolean.TRUE.equals(p.getTitulaire()))
                titularisations++;

            Resultat resultat = p.getRencontre().getResultat();
            if (resultat != null) {
                matchsAvecResultat++;
                if (resultat == Resultat.VICTOIRE)
                    victoires++;
            }

            if (p.getNote() != null) {
                nbNotes++;
                sommeNotes += p.getNote();
            }
        }

        Map<String, Object> stats = new LinkedHashMap<>();
        stats.put("selections", selections);
        stats.put("titularisations", titularisations);
        stats.put("remplacements", selections - titularisations);
        stats.put("noteMoyenne", nbNotes == 0 ? null : (double) sommeNotes / nbNotes);
        stats.put("pourcentageVictoires", matchsAvecResultat == 0 ? 0 : victoires * 100.0 / matchsAvecResultat);
        return stats;
    }
}
