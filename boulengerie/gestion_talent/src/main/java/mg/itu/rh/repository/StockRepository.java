package mg.itu.rh.repository;

import mg.itu.rh.models.ingredient.StockIngredient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface StockRepository extends JpaRepository<StockIngredient, Integer> {
    @Query(value = "SELECT vri.reste FROM vue_reste_ingredient vri WHERE ingredient_id = :id", nativeQuery = true)
    double getResteIngredientById(Integer id);
}
