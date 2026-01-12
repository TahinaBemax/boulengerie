package mg.itu.rh.repository;


import mg.itu.rh.models.produit.Produit;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProduitRepository extends JpaRepository<Produit, Integer> {
}
