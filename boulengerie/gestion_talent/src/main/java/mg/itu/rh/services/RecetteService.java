package mg.itu.rh.services;

import mg.itu.rh.models.Ingredient;
import mg.itu.rh.models.produit.Produit;
import mg.itu.rh.models.recette.Recette;
import mg.itu.rh.repository.RecetteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecetteService {
    RecetteRepository recetteRepository;
    ProduitService produitService;
    IngredientService ingredientService;

    @Autowired
    public RecetteService(RecetteRepository recetteRepository, ProduitService produitService, IngredientService ingredientService) {
        this.recetteRepository = recetteRepository;
        this.produitService = produitService;
        this.ingredientService = ingredientService;
    }


    public Recette addRecette(Recette recette) {
/*        Produit produit = produitService.produitRepository.findById(produitId)
                .orElseThrow(() -> new RuntimeException("Produit not found"));
        Ingredient ingredient = ingredientService.findById(ingredientId);

        Recette recette = new Recette();
        recette.setProduit(produit);
        recette.setIngredient(ingredient);
        recette.setQte(qte);
        recette.setUniteMesure(uniteMesure);*/

        return recetteRepository.save(recette);
    }

    public List<Ingredient> getIngredients() {
        return ingredientService.findAll();
    }

    public List<Produit> getProduits() {
        return produitService.getProduits();
    }

    public Recette getById(Integer id) {
        return recetteRepository.findById(id).orElseThrow();
    }

    public List<Recette> getRecettes() {
        return recetteRepository.findAll();
    }

    public void delete(Integer id) {
        recetteRepository.deleteById(id);
    }

    public List<Recette> getRecettesByProduit(Produit produit) {
        return recetteRepository.findByProduit(produit);
    }
}
