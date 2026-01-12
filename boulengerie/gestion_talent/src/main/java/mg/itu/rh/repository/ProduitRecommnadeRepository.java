package mg.itu.rh.repository;

import mg.itu.rh.models.produit.ProduitRecommande;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProduitRecommnadeRepository extends JpaRepository<ProduitRecommande, Integer> {

    @Query("SELECT p FROM ProduitRecommande p WHERE EXTRACT(MONTH FROM p.recommandeLe) = :mois AND EXTRACT(YEAR FROM p.recommandeLe) = :annee ")
    List<ProduitRecommande> FiltrerParMois (int mois, int annee);

    @Query("SELECT p FROM ProduitRecommande p WHERE EXTRACT(YEAR FROM p.recommandeLe) = :annee ORDER BY EXTRACT(MONTH FROM p.recommandeLe)")
        List<ProduitRecommande> FiltrerParAnnee ( int annee);

    @Query("SELECT p FROM ProduitRecommande p WHERE EXTRACT(MONTH FROM p.recommandeLe) = :mois AND EXTRACT(YEAR FROM p.recommandeLe) = :annee AND p.produit.id = :id ")
    ProduitRecommande getProduitRecommandeByProduitIdAndDate (Integer id, int mois, int annee);

    @Query("SELECT p FROM ProduitRecommande p WHERE EXTRACT(MONTH FROM p.recommandeLe) >= :mois AND EXTRACT(YEAR FROM p.recommandeLe) >= :annee")
    List<ProduitRecommande> getProduitRecommandeDuMois ( int mois, int annee);
}
