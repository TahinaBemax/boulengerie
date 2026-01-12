package mg.itu.rh.repository;


import mg.itu.rh.models.commande.Commande;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommandeRepository extends JpaRepository<Commande, Integer> {
}
