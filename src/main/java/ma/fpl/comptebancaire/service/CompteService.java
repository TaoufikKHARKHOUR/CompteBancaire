package ma.fpl.comptebancaire.service;

import java.util.List;

import ma.fpl.comptebancaire.entities.Compte;
import ma.fpl.comptebancaire.repository.CompteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CompteService {

    private final CompteRepository compteRepository;

    public CompteService(CompteRepository compteRepository) {
        this.compteRepository = compteRepository;
    }

    // Ajouter un compte
    public Compte ajouter(Compte compte) {
        return compteRepository.save(compte);
    }

    // Afficher tous les comptes
    public List<Compte> afficherTous() {
        return compteRepository.findAll();
    }

    // Afficher un compte par son id
    public Compte afficher(Long id) {
        return compteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Compte introuvable avec l'id " + id));
    }

    // Mettre à jour un compte
    public Compte modifier(Long id, Compte nouveau) {
        Compte compte = afficher(id);
        compte.setNom(nouveau.getNom());
        compte.setTel(nouveau.getTel());
        compte.setSolde(nouveau.getSolde());
        return compteRepository.save(compte);
    }

    // Supprimer un compte
    public void supprimer(Long id) {
        compteRepository.deleteById(id);
    }

    // Créditer un compte d'un montant donné
    @Transactional
    public Compte crediter(Long id, double montant) {
        if (montant <= 0) {
            throw new IllegalArgumentException("Le montant doit être positif");
        }
        Compte compte = afficher(id);
        compte.setSolde(compte.getSolde() + montant);
        return compteRepository.save(compte);
    }

    // Débiter un compte d'un montant donné
    @Transactional
    public Compte debiter(Long id, double montant) {
        if (montant <= 0) {
            throw new IllegalArgumentException("Le montant doit être positif");
        }
        Compte compte = afficher(id);
        if (compte.getSolde() < montant) {
            throw new IllegalArgumentException("Solde insuffisant");
        }
        compte.setSolde(compte.getSolde() - montant);
        return compteRepository.save(compte);
    }

    // Consulter le solde d'un compte
    public double consulterSolde(Long id) {
        return afficher(id).getSolde();
    }
}