package mg.itu.rh.services;

import mg.itu.rh.models.produit.ProduitRecommande;
import mg.itu.rh.repository.ProduitRecommnadeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

@Service
public class ProduitRecommandeService {
    @Autowired
    ProduitRecommnadeRepository recommandeRepository;

    public ProduitRecommande save(ProduitRecommande produitRecommande) throws Exception {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(produitRecommande.getRecommandeLe());

        int month = calendar.get(Calendar.MONTH) + 1; // Month is 0-based (0 = January)
        int year = calendar.get(Calendar.YEAR);

        ProduitRecommande pr = recommandeRepository.getProduitRecommandeByProduitIdAndDate(produitRecommande.getProduit().getId(), month, year);
        if( pr != null)
            throw new Exception("Efa ao io");

        return recommandeRepository.save(produitRecommande);
    }

    public List<ProduitRecommande> getList(){
        Date d = new Date();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(d);

        int month = calendar.get(Calendar.MONTH) + 1; // Month is 0-based (0 = January)
        int year = calendar.get(Calendar.YEAR);
        return recommandeRepository.getProduitRecommandeDuMois(month, year);
    }
    public List<ProduitRecommande> getListProduitRecommandeParDate(LocalDate date){
        int mois = date.getMonth().getValue();
        int annee = date.getYear();

        return recommandeRepository.FiltrerParMois( mois,annee);
    }


    public ProduitRecommande getById(Integer id) {
        return recommandeRepository.findById(id).orElseThrow();
    }

    public void deleteById(Integer id) {
        recommandeRepository.deleteById(id);
    }

    public List<ProduitRecommande> getListProduitRecommandeParAnnee(LocalDate date) {
        int annee = date.getYear();

        return recommandeRepository.FiltrerParAnnee(annee);
    }
}
