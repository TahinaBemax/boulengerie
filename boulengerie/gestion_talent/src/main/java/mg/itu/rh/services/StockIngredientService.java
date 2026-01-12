package mg.itu.rh.services;

import mg.itu.rh.models.ingredient.StockIngredient;
import mg.itu.rh.repository.StockRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StockIngredientService {
    StockRepository stockRepository;

    @Autowired
    public StockIngredientService(StockRepository stockRepository) {
        this.stockRepository = stockRepository;
    }

    public double getResteIngredient(Integer id){
        return stockRepository.getResteIngredientById(id);
    }

    public StockIngredient save(StockIngredient si) {
        return stockRepository.save(si);
    }
}
