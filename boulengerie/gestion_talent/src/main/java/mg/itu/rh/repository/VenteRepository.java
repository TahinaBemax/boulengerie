package mg.itu.rh.repository;

import jakarta.persistence.Tuple;
import mg.itu.rh.models.vente.Vente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

public interface VenteRepository extends JpaRepository<Vente, Integer> {
    @Query(value = "SELECT v.* FROM category c\n" +
            "    JOIN produit p ON c.categorie_id = p.categorie_id\n" +
            "    JOIN vente v ON p.produit_id = v.produit_id\n" +
            "    WHERE c.categorie_id= :id ;", nativeQuery = true)
    List<Vente> FilterByCategory(Integer id);

    @Query(value = "SELECT v.* FROM sous_categorie s\n" +
            "    JOIN category c ON c.categorie_id = s.categorie_id\n" +
            "    JOIN produit p ON c.categorie_id = p.categorie_id\n" +
            "    JOIN vente v ON p.produit_id = v.produit_id\n" +
            "    WHERE s.sous_categorie_id= :id ;",nativeQuery = true)
    List<Vente> FilterBySousCategorie(Integer id);

    @Query(value = "SELECT v.* FROM sous_categorie s\n" +
            "    JOIN category c ON c.categorie_id = s.categorie_id\n" +
            "    JOIN produit p ON c.categorie_id = p.categorie_id\n" +
            "    JOIN vente v ON p.produit_id = v.produit_id\n" +
            "    WHERE s.sous_categorie_id= :idSousCat AND c.categorie_id= :idCategory2 ;",nativeQuery = true)
    List<Vente> FilterBySousCategorieAndCategory(Integer idSousCat, Integer idCategory2);


    @Query(value = "SELECT v.* FROM client c JOIN vente v ON v.client_id = c.client_id WHERE v.vendu_le = :daty", nativeQuery = true)
    List<Vente> GetVenteByDate(Date daty);


    List<Vente> findAllByProduitIdAndVenduLe(Integer produitId, Date daty);

    @Query(value = "SELECT v FROM Vente v WHERE v.vendeur.sexe.id = :id AND v.venduLe BETWEEN :debut AND :fin ")
    List<Vente> findAllBetweenDate(Date debut, Date fin, Integer id);
    @Query(value = "SELECT v FROM Vente v WHERE v.vendeur.id = :id")
    List<Vente> findAllBySexe(Integer id);
}
