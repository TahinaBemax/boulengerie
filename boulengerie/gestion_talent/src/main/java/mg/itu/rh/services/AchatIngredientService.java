package mg.itu.rh.services;

import mg.itu.rh.models.achat.AchatIngredient;
import mg.itu.rh.models.ingredient.StockIngredient;
import mg.itu.rh.models.stock.EtatStock;
import mg.itu.rh.repository.AchatIngredientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Service
public class AchatIngredientService {
    AchatIngredientRepository achatIngredientRepository;
    StockIngredientService stockIngredientService;

    @Autowired
    public AchatIngredientService(AchatIngredientRepository achatIngredientRepository, StockIngredientService stockIngredientService) {
        this.achatIngredientRepository = achatIngredientRepository;
        this.stockIngredientService = stockIngredientService;
    }

    @Transactional
    public void save(AchatIngredient achatIngredient) {
        achatIngredient.setAcheteLe(new Date());

        EtatStock etatStock = new EtatStock();
        etatStock.setId(1);

        StockIngredient si = new StockIngredient(
                null,
                achatIngredient.getQte(),
                new Date(),
                etatStock,
                achatIngredient.getIngredient()
                );

        stockIngredientService.save(si);
        achatIngredientRepository.saveAndFlush(achatIngredient);
    }

    public List<AchatIngredient> getAchatIngredients() {
        return achatIngredientRepository.findAll();
    }

    public void delete(Integer id) {
    }
}
