package mg.itu.rh.services;

import jakarta.persistence.Tuple;
import mg.itu.rh.models.vente.Vente;
import mg.itu.rh.repository.VenteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VenteService {
    @Autowired
    VenteRepository venteRepository;
    public List<Vente> getFiltreResultat(Integer idCategory, Integer idSousCategory){
        if (idCategory != null && idSousCategory != null) {
            return venteRepository.FilterBySousCategorieAndCategory(idSousCategory, idCategory);
        } else if(idCategory == null && idSousCategory != null)
            return venteRepository.FilterBySousCategorie(idSousCategory);
        else if (idCategory != null && idSousCategory == null) {
            return venteRepository.FilterByCategory(idCategory);
        }
        return venteRepository.findAll();
    }

    public Vente create(Vente vente) {
        return venteRepository.save(vente);
    }

}
