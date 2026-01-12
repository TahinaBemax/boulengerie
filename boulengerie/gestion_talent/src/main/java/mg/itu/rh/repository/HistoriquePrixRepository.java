package mg.itu.rh.repository;

import mg.itu.rh.models.produit.HistoriquePrix;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Date;
import java.util.List;

public interface HistoriquePrixRepository extends JpaRepository<HistoriquePrix,Integer> {
    @Query(value = "SELECT * FROM historique_prix as p WHERE DATE(p.date_modification) BETWEEN :debut AND :fin ",nativeQuery = true)
    List<HistoriquePrix> filtrerPrixByDate(Date debut, Date fin);

    @Query(value = "SELECT * FROM historique_prix as p WHERE DATE(p.date_modification) BETWEEN :debut AND :fin AND p.produit_id = :idProduit ",nativeQuery = true)
    List<HistoriquePrix> filtrerPrixByDateEtProduitId(Integer idProduit, Date debut, Date fin);

    @Query(value = "SELECT * FROM historique_prix as p WHERE p.produit_id = :idProduit ",nativeQuery = true)
    List<HistoriquePrix> filtrerPrixByProduitId(Integer idProduit);
}
