package mg.itu.rh.controllers;

import jakarta.persistence.Tuple;
import jakarta.validation.Valid;
import mg.itu.rh.models.categorie.Category;
import mg.itu.rh.models.production.Production;
import mg.itu.rh.models.produit.Produit;
import mg.itu.rh.repository.CategoryRepository;
import mg.itu.rh.repository.IngredientRepository;
import mg.itu.rh.repository.RecetteRepository;
import mg.itu.rh.services.ProductionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping(path = "/productions")
public class ProductionController {
    ProductionService productionService;

    @Autowired
    IngredientRepository ingredientRepository;

    @Autowired
    CategoryRepository categoryRepository;

    @Autowired
    public ProductionController(ProductionService productionService) {
        this.productionService = productionService;
    }

    @GetMapping("/form")
    public String formProductionPage(@RequestParam(value = "id", required = false) Integer id, Model model){
        List<Produit> produits = productionService.getProduits();
        Production p = (id != null) ? productionService.findById(id) : new Production();

        model.addAttribute("produits", produits);
        model.addAttribute("production", p);
        return "backoffice/formulaire/production-form";
    }


    @PostMapping
    public String saveProduction(
            @Valid
            @ModelAttribute("production")Production p, BindingResult bindingResult, Model model)
    {
        if (bindingResult.hasErrors()){
            List<Produit> produits = productionService.getProduits();
            model.addAttribute("produits", produits);

            return "backoffice/formulaire/production-form";
        }

        try {
            productionService.save(p);
        } catch (Exception e) {
            List<Produit> produits = productionService.getProduits();

            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("produits", produits);

            return "backoffice/formulaire/production-form";
        }
        return "redirect:/productions";
    }

    @GetMapping("/delete/{id}")
    public String deleteProduit(@PathVariable("id") Integer id){
        productionService.delete(id);
        return "redirect:/productions";
    }

    @GetMapping
    public String listProductionPage(@RequestParam(value = "ingredientId", required = false) Integer ingredientId,
                                           @RequestParam(value = "categorieId", required = false) Integer categorieId, Model model){
        try {
            if ((ingredientId == null && categorieId == null)) {
                model.addAttribute("productions", productionService.getProductions());
            } else if(ingredientId != null && categorieId == null){
                model.addAttribute("productions", productionService.getProductionFiltred(ingredientId, null));
            } else if (ingredientId == null && categorieId != null){
                model.addAttribute("productions", productionService.getProductionFiltred(null, categorieId));
            } else {
                model.addAttribute("productions", productionService.getProductionFiltred(ingredientId, categorieId));
            }

            model.addAttribute("ingredientId", ingredientId);
            model.addAttribute("categorieId", categorieId);
            model.addAttribute("ingredients", ingredientRepository.findAll());
            model.addAttribute("categories", categoryRepository.findAll());
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
        }

        return "backoffice/production-list";
    }


}
