package ma.fpl.comptebancaire.repository;

import ma.fpl.comptebancaire.entities.Compte;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompteRepository extends JpaRepository<Compte, Long> {
}