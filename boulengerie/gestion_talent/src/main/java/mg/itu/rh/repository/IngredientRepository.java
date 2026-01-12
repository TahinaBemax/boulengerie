package mg.itu.rh.repository;

import mg.itu.rh.models.Ingredient;
import mg.itu.rh.models.produit.Produit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface IngredientRepository extends JpaRepository<Ingredient, Integer> {

/*    @Query(value = "SELECT r FROM Recette ")
    List<Produit> getAllByIdPorduit(Integer idProduit);*/
}
