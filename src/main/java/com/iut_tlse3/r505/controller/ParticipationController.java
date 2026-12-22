package com.iut_tlse3.r505.controller;

import java.time.LocalDate;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.server.ResponseStatusException;

import com.iut_tlse3.r505.model.Joueur;
import com.iut_tlse3.r505.model.Participation;
import com.iut_tlse3.r505.model.Rencontre;
import com.iut_tlse3.r505.model.enums.PositionPreferee;
import com.iut_tlse3.r505.model.enums.Status;
import com.iut_tlse3.r505.repository.JoueurRepository;
import com.iut_tlse3.r505.repository.ParticipationRepository;
import com.iut_tlse3.r505.repository.RencontreRepository;
import com.iut_tlse3.r505.security.AccesEquipe;

@Controller // This means that this class is a Controller
@RequestMapping(path = "/participations")
@PreAuthorize("hasRole('ENTRAINEUR')") // La feuille de match contient les notes des joueurs
public class ParticipationController {
    private final ParticipationRepository participationRepository;
    private final JoueurRepository joueurRepository;
    private final RencontreRepository rencontreRepository;
    private final AccesEquipe accesEquipe;

    ParticipationController(ParticipationRepository participationRepository, JoueurRepository joueurRepository,
            RencontreRepository rencontreRepository, AccesEquipe accesEquipe) {
        this.participationRepository = participationRepository;
        this.joueurRepository = joueurRepository;
        this.rencontreRepository = rencontreRepository;
        this.accesEquipe = accesEquipe;
    }

    @PostMapping(path = "/add") // Map ONLY POST Requests
    public @ResponseBody String addNewParticipation(
            @RequestParam int joueurId,
            @RequestParam int rencontreId,
            @RequestParam Boolean titulaire,
            @RequestParam PositionPreferee poste) {

        Optional<Joueur> joueur = joueurRepository.findById(joueurId);
        if (joueur.isEmpty())
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Joueur introuvable");
        accesEquipe.verifier(joueur.get().getEquipe());
        if (joueur.get().getStatus() != Status.ACTIF)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Joueur non actif");

        Optional<Rencontre> rencontre = rencontreRepository.findById(rencontreId);
        if (rencontre.isEmpty())
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Rencontre introuvable");
        accesEquipe.verifier(rencontre.get().getEquipe());

        // Peut arriver avec un modérateur, qui a accès à toutes les équipes
        if (!joueur.get().getEquipe().getId().equals(rencontre.get().getEquipe().getId()))
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Le joueur et la rencontre ne sont pas de la même équipe");

        if (participationRepository.existsByJoueurIdAndRencontreId(joueurId, rencontreId))
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Joueur déjà sur la feuille de match");

        Participation p = new Participation();
        p.setJoueur(joueur.get());
        p.setRencontre(rencontre.get());
        p.setTitulaire(titulaire);
        p.setPoste(poste);
        if (posteDejaPris(p))
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Il y a déjà un titulaire à ce poste");

        participationRepository.save(p);
        devalider(p.getRencontre());
        return "Saved";
    }

    // Un seul titulaire par poste
    private boolean posteDejaPris(Participation p) {
        if (!p.getTitulaire())
            return false;
        for (Participation autre : participationRepository.findByRencontreId(p.getRencontre().getId())) {
            if (autre.getTitulaire() && autre.getPoste() == p.getPoste() && !autre.getId().equals(p.getId()))
                return true;
        }
        return false;
    }

    // La feuille de match a changé, il faut la valider à nouveau
    private void devalider(Rencontre r) {
        r.setFeuilleValidee(false);
        rencontreRepository.save(r);
    }

    // Il faut au minimum un titulaire à chaque poste
    @PostMapping(path = "/valider")
    public @ResponseBody String validerFeuille(@RequestParam int rencontreId) {
        Optional<Rencontre> rencontre = rencontreRepository.findById(rencontreId);
        if (rencontre.isEmpty())
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Rencontre introuvable");
        Rencontre r = rencontre.get();
        accesEquipe.verifier(r.getEquipe());

        for (PositionPreferee poste : PositionPreferee.values()) {
            if (!participationRepository.existsByRencontreIdAndPosteAndTitulaireTrue(rencontreId, poste))
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Il manque un titulaire au poste " + poste);
        }

        r.setFeuilleValidee(true);
        rencontreRepository.save(r);
        return "Validated";
    }

    // Feuille de match d'une rencontre
    @GetMapping(path = "/findByRencontre")
    public @ResponseBody Iterable<Participation> getParticipationsByRencontre(@RequestParam int rencontreId) {
        Optional<Rencontre> rencontre = rencontreRepository.findById(rencontreId);
        if (rencontre.isEmpty())
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Rencontre introuvable");
        accesEquipe.verifier(rencontre.get().getEquipe());
        return participationRepository.findByRencontreId(rencontreId);
    }

    @PostMapping(path = "/update")
    public @ResponseBody String updateParticipation(
        @RequestParam int id,
        @RequestParam(required = false) Boolean titulaire,
        @RequestParam(required = false) PositionPreferee poste,
        @RequestParam(required = false) Integer note) {

        Optional<Participation> participation = participationRepository.findById(id);
        if (participation.isEmpty())
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Participation introuvable");
        Participation p = participation.get();
        accesEquipe.verifier(p.getRencontre().getEquipe());

        if (titulaire != null)
            p.setTitulaire(titulaire);
        if (poste != null)
            p.setPoste(poste);
        if (posteDejaPris(p))
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Il y a déjà un titulaire à ce poste");
        if (note != null) {
            if (note < 1 || note > 5)
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La note doit être entre 1 et 5");
            if (p.getRencontre().getDateRencontre().isAfter(LocalDate.now()))
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Note impossible pour un match à venir");
            p.setNote(note);
        }
        participationRepository.save(p);
        if (titulaire != null || poste != null)
            devalider(p.getRencontre());
        return "Updated";
    }

    @DeleteMapping(path = "/deleteById")
    public @ResponseBody Object deleteParticipationById(@RequestParam int id) {
        Optional<Participation> participation = participationRepository.findById(id);
        if (participation.isEmpty())
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Participation introuvable");
        Rencontre r = participation.get().getRencontre();
        accesEquipe.verifier(r.getEquipe());
        participationRepository.deleteById(id);
        devalider(r);
        return "Deleted";
    }
}
