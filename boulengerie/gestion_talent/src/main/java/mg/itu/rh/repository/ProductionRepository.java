package mg.itu.rh.repository;

import jakarta.persistence.Tuple;
import mg.itu.rh.models.production.Production;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProductionRepository extends JpaRepository<Production, Integer> {
    @Query(value = "SELECT\n" +
            "    pr.produit_id,\n" +
            "    COALESCE(SUM(pr.qte), 0) - COALESCE(SUM(v.qte), 0) AS stock_restant\n" +
            "FROM\n" +
            "    production pr\n" +
            "        LEFT JOIN\n" +
            "    vente v ON pr.produit_id = v.produit_id WHERE pr.produit_id = :id\n" +
            "GROUP BY\n" +
            "    pr.produit_id\n" +
            "ORDER BY\n" +
            "    stock_restant DESC;", nativeQuery = true)
    int resteProduit(Integer id);

    @Query(value = "SELECT pr.* FROM\n" +
            "(SELECT prod.* FROM production prod JOIN recette r ON prod.produit_id = r.produit_id WHERE r.ingredient_id= :ingredient_id) as pr\n" +
            "    JOIN produit p ON  pr.produit_id = p.produit_id WHERE  p.categorie_id = :categorie_id \n" , nativeQuery = true)
    List<Production> fiterByIngredientAndCategorie(Integer ingredient_id, Integer categorie_id);

    @Query(value = "SELECT pr.* FROM\n" +
            "(SELECT prod.* FROM production prod JOIN recette r ON prod.produit_id = r.produit_id WHERE r.ingredient_id= :ingredient_id) as pr\n" +
            "    JOIN produit p ON  pr.produit_id = p.produit_id \n" , nativeQuery = true)
    List<Production> fiterByIngredient(Integer ingredient_id);

    @Query(value = "SELECT pr.* FROM\n" +
            "(SELECT prod.* FROM production prod JOIN recette r ON prod.produit_id = r.produit_id) as pr\n" +
            "    JOIN produit p ON  pr.produit_id = p.produit_id WHERE  p.categorie_id = :categorie_id\n" , nativeQuery = true)
    List<Production> fiterByCategorie(Integer categorie_id);


}
