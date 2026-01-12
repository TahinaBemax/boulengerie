package mg.itu.rh.services;

import mg.itu.rh.models.Ingredient;
import mg.itu.rh.repository.IngredientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IngredientService {
    IngredientRepository ingredientRepository;

    @Autowired
    public IngredientService(IngredientRepository ingredientRepository) {
        this.ingredientRepository = ingredientRepository;
    }

    public Ingredient save(Ingredient ingredient) throws Exception {
        Ingredient saved = ingredientRepository.save(ingredient);
        if ( saved == null) {
            throw new Exception("Une erreur est survenue lors de l'insertion de l'ingredient");
        }
        return saved;
    }

    public Ingredient update(Ingredient ingredient){
        return ingredientRepository.save(ingredient);
    }

    public void delete(Integer id){
        ingredientRepository.deleteById(id);
    }

    public Ingredient findById(Integer id){
        return ingredientRepository.findById(id).orElseThrow();
    }

    public List<Ingredient> findAll(){
        return ingredientRepository.findAll();
    }

/*    public List<Ingredient> findByProduit(Integer idProduit){
        return ingredientRepository
    }*/
}
