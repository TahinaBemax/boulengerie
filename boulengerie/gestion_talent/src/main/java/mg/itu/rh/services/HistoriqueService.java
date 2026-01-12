package mg.itu.rh.services;

import mg.itu.rh.models.produit.HistoriquePrix;
import mg.itu.rh.models.vente.Vente;
import mg.itu.rh.repository.HistoriquePrixRepository;
import mg.itu.rh.repository.VenteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;

@Service
public class HistoriqueService {
    @Autowired
    HistoriquePrixRepository historiquePrixRepository;
    public List<HistoriquePrix> getFiltreResultat(Integer idProduit,String debut, String fin) throws ParseException {
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");

        if (debut != null && !debut.isEmpty() && fin != null && !fin.isEmpty()) {
            if (idProduit != null)
                return historiquePrixRepository.filtrerPrixByDateEtProduitId(idProduit,formatter.parse(debut),formatter.parse(fin));

            return  historiquePrixRepository.filtrerPrixByDate(formatter.parse(debut),formatter.parse(fin));
        } else if(debut != null && !debut.isEmpty()) {
            if (idProduit != null)
                return historiquePrixRepository.filtrerPrixByDateEtProduitId(idProduit, formatter.parse(debut), formatter.parse(debut));

            return historiquePrixRepository.filtrerPrixByDate(formatter.parse(debut), formatter.parse(debut));
        }
        else if(fin != null && !fin.isEmpty()) {
            if (idProduit != null)
                return historiquePrixRepository.filtrerPrixByDateEtProduitId(idProduit, formatter.parse(fin), formatter.parse(fin));

            return historiquePrixRepository.filtrerPrixByDate(formatter.parse(debut), formatter.parse(debut));
        }
        else if (idProduit != null ) {
            return historiquePrixRepository.filtrerPrixByProduitId(idProduit);
        } else {
            return historiquePrixRepository.findAll();
        }
    }



}
