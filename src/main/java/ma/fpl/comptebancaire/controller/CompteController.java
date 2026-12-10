package ma.fpl.comptebancaire.controller;


import java.util.List;

import ma.fpl.comptebancaire.entities.Compte;
import ma.fpl.comptebancaire.service.CompteService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/comptes")
public class CompteController {

    private final CompteService compteService;

    public CompteController(CompteService compteService) {
        this.compteService = compteService;
    }

    @PostMapping
    public Compte ajouter(@RequestBody Compte compte) {
        return compteService.ajouter(compte);
    }

    @GetMapping
    public List<Compte> afficherTous() {
        return compteService.afficherTous();
    }

    @GetMapping("/{id}")
    public Compte afficher(@PathVariable Long id) {
        return compteService.afficher(id);
    }

    @PutMapping("/{id}")
    public Compte modifier(@PathVariable Long id, @RequestBody Compte compte) {
        return compteService.modifier(id, compte);
    }

    @DeleteMapping("/{id}")
    public void supprimer(@PathVariable Long id) {
        compteService.supprimer(id);
    }

    @PutMapping("/{id}/crediter")
    public Compte crediter(@PathVariable Long id, @RequestParam double montant) {
        return compteService.crediter(id, montant);
    }

    @PutMapping("/{id}/debiter")
    public Compte debiter(@PathVariable Long id, @RequestParam double montant) {
        return compteService.debiter(id, montant);
    }

    @GetMapping("/{id}/solde")
    public double consulterSolde(@PathVariable Long id) {
        return compteService.consulterSolde(id);
    }
}