package mg.itu.rh.repository;

import jakarta.persistence.Tuple;
import mg.itu.rh.models.personne.Vendeur;
import mg.itu.rh.models.vente.Vente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

public interface VendeurRepository extends JpaRepository<Vendeur, Integer> {
    @Query(value = "SELECT v.vendeur FROM Vente v WHERE v.venduLe BETWEEN :debut AND :fin ")
    List<Vendeur> findAllBetweenDate(Date debut, Date fin);

    @Query(value = "SELECT v.vendeur FROM Vente v WHERE v.vendeur.id =:id AND v.venduLe BETWEEN :debut AND :fin ")
    List<Vendeur> findAllByVendeurAndBetweenDate(Integer id, Date debut, Date fin);

    @Query(value = "SELECT v.vendeur FROM Vente v WHERE v.vendeur.sexe.id =:id AND v.venduLe BETWEEN :debut AND :fin ")
    List<Vendeur> findAllBySexeAndBetweenDate(Integer id, Date debut, Date fin);

    @Query(value = "SELECT v.vendeur FROM Vente v WHERE v.vendeur.sexe.id =:id")
    List<Vendeur> findAllBySexe(Integer id);



    @Query(value = "SELECT SUM(vente.qte * vente.prix_unitaire * vente.commission) as commission, v.vendeur_id\n" +
            "FROM vendeur v JOIN vente ON v.vendeur_id = vente.vendeur_id\n" +
            "GROUP BY v.vendeur_id;", nativeQuery = true)
    /**
     * Total commmission pour chaque vendeur
     * return l'id du vendeur et la commission total
     * @return List<Tuple>
     */
    List<Tuple> sommeCommissionParVendeur();



    @Query(value = "SELECT SUM(vente.qte * vente.prix_unitaire * vente.commission) as commission, v.vendeur_id\n" +
            "FROM vendeur v JOIN vente ON v.vendeur_id = vente.vendeur_id\n" +
            "WHERE vente.vendu_le BETWEEN :debut AND :fin \n" +
            "GROUP BY v.vendeur_id;", nativeQuery = true)
    /**
     * Total commmission pour chaque vendeur entre deux date
     * return l'id du vendeur et la commission total
     * @return List<Tuple>
     */
    List<Tuple> sommeCommissionParVendeurEtDate(Date debut, Date fin);



    @Query(value = "SELECT SUM(vente.qte * vente.prix_unitaire * vente.commission) as commission, v.sexe_id, vente.vendeur_id\n" +
            "FROM vendeur v JOIN vente ON v.vendeur_id = vente.vendeur_id\n" +
            "GROUP BY v.sexe_id, vente.vendeur_id;", nativeQuery = true)
    /**
     * Total commmission par sexe
     * return l'id du sexe, la commission total et l'id du venduer
     * @return List<Tuple>
     */
    List<Tuple> sommeCommissionGroupbySexeEtVendeur();


    /**
     * Total commmission par sexe entre deux date
     * return l'id du sexe, la commission total et l'id du venduer
     * @return List<Tuple>
     */
    @Query(value = "SELECT SUM(vente.qte * vente.prix_unitaire * vente.commission) as commission, v.sexe_id, vente.vendeur_id\n" +
            "FROM vendeur v JOIN vente ON v.vendeur_id = vente.vendeur_id\n" +
            "WHERE vente.vendu_le BETWEEN :debut AND :fin \n" +
            "GROUP BY v.sexe_id, vente.vendeur_id", nativeQuery = true)
    List<Tuple> sommeCommissionGroupbySexeEntreDate(Date debut, Date fin);
}
