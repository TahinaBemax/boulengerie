package mg.itu.rh.services;

import lombok.Getter;
import mg.itu.rh.models.categorie.Category;
import mg.itu.rh.models.produit.HistoriquePrix;
import mg.itu.rh.models.produit.Produit;
import mg.itu.rh.repository.CategoryRepository;
import mg.itu.rh.repository.HistoriquePrixRepository;
import mg.itu.rh.repository.ProduitRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@Getter
public class ProduitService {
    ProduitRepository produitRepository;
    CategoryRepository categoryRepository;

    @Autowired
    HistoriquePrixRepository historiquePrixRepository;

    @Autowired
    public ProduitService(ProduitRepository produitRepository, CategoryRepository categoryRepository) {
        this.produitRepository = produitRepository;
        this.categoryRepository = categoryRepository;
    }


    @Transactional
    public Produit save(Produit produit){
        if (produit.getId() != null){
            Produit ancien = produitRepository.findById(produit.getId()).orElseThrow();
            if (produit.getPrix() != ancien.getPrix()){
                HistoriquePrix hp = new HistoriquePrix();
                hp.setAncienPrix(new BigDecimal(ancien.getPrix()));
                hp.setPrixActuel(new BigDecimal(produit.getPrix()));
                hp.setProduit(ancien);
                hp.setDateModification(LocalDateTime.now());

                historiquePrixRepository.save(hp);
                return produitRepository.save(produit);
            }
        }
        return produitRepository.save(produit);
    }

    public void deleteById(Integer id) {
        produitRepository.deleteById(id);
    }

    public List<Produit> getProduits() {
        return produitRepository.findAll();
    }
}
