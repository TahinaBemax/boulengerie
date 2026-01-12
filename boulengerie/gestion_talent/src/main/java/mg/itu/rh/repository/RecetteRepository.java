package mg.itu.rh.repository;

import mg.itu.rh.models.Ingredient;
import mg.itu.rh.models.produit.Produit;
import mg.itu.rh.models.recette.Recette;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RecetteRepository extends JpaRepository<Recette, Integer> {
    List<Recette> findByProduit(Produit p);
}
