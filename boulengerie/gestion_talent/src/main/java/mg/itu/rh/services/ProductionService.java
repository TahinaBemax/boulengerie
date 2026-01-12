package mg.itu.rh.services;

import jakarta.persistence.Tuple;
import mg.itu.rh.models.ingredient.StockIngredient;
import mg.itu.rh.models.production.Production;
import mg.itu.rh.models.produit.Produit;
import mg.itu.rh.models.recette.Recette;
import mg.itu.rh.models.stock.EtatStock;
import mg.itu.rh.repository.ProductionRepository;
import mg.itu.rh.repository.ProduitRepository;
import mg.itu.rh.repository.StockRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Service
public class ProductionService {
    ProductionRepository productionRepository;
    ProduitRepository produitRepository;
    
    @Autowired
    RecetteService recetteService;

    @Autowired
    StockIngredientService stockIngredientService;

    @Autowired
    public ProductionService(ProductionRepository productionRepository, ProduitRepository produitRepository) {
        this.productionRepository = productionRepository;
        this.produitRepository = produitRepository;
    }

    public List<Produit> getProduits() {
        return produitRepository.findAll();
    }

    public Production findById(Integer id) {
        return productionRepository.findById(id).orElseThrow();
    }

    @Transactional
    public Production save(Production p) throws Exception {
        if (p.getId() != null ){
            //update
            return productionRepository.save(p);
        }

        List<Recette> recettes = recetteService.getRecettesByProduit(p.getProduit());

        EtatStock etatStock = new EtatStock();
        //sorti
        etatStock.setId(2);

        for (Recette recette : recettes) {
            double qteIngredientNecessaire = recette.getQte() * p.getQte();
            double resteEnStock = stockIngredientService.getResteIngredient(recette.getIngredient().getId());

            if (qteIngredientNecessaire > resteEnStock) throw new Exception(recette.getIngredient().getNom() + " insuffisant(e).");

            StockIngredient si = new StockIngredient(
                    null,
                    qteIngredientNecessaire,
                    new Date(),
                    etatStock,
                    recette.getIngredient()
            );

            stockIngredientService.save(si);
        }

        return productionRepository.save(p);
    }

    public void delete(Integer id) {
        productionRepository.deleteById(id);
    }

    public List<Production> getProductions() {
        return productionRepository.findAll();
    }

    public int getReste(Integer idProduit) {
        return productionRepository.resteProduit(idProduit);
    }

    public List<Production> getProductionFiltred(Integer ingredient_id, Integer categorie_id) {

        if (ingredient_id != null && categorie_id == null)
            return productionRepository.fiterByIngredient(ingredient_id);

        if (categorie_id != null && ingredient_id == null)
            return productionRepository.fiterByCategorie(categorie_id);

        return productionRepository.fiterByIngredientAndCategorie(ingredient_id, categorie_id);
    }
}
