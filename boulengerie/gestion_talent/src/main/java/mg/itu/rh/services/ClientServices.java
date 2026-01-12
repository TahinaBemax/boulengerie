package mg.itu.rh.services;

import mg.itu.rh.models.vente.Vente;
import mg.itu.rh.repository.ClientRepository;
import mg.itu.rh.repository.VenteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class ClientServices {
    @Autowired
    ClientRepository clientRepository;
    @Autowired
    VenteRepository venteRepository;

    public List<Vente> GetClientByDateAchat(Date daty) {
        if(daty == null)
        {
            return venteRepository.GetVenteByDate(new Date());
        }
        return venteRepository.GetVenteByDate(daty);
    }

    public List<Vente> getClientsByProduitAndDateAchat(Integer produitId, Date daty) {
        if (produitId != null && daty != null){
            return venteRepository.findAllByProduitIdAndVenduLe(produitId, daty);
        } else if (daty == null && produitId != null) {
            return venteRepository.findAllByProduitIdAndVenduLe(produitId, new Date());
        }  else if(daty != null && produitId == null) {
            return venteRepository.GetVenteByDate(daty);
        }
        return venteRepository.GetVenteByDate(daty);
    }
}
