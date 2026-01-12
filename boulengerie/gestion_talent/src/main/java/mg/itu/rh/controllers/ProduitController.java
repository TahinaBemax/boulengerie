package mg.itu.rh.controllers;

import jakarta.validation.Valid;
import mg.itu.rh.models.categorie.Category;
import mg.itu.rh.models.commande.Commande;
import mg.itu.rh.models.produit.Produit;
import mg.itu.rh.repository.TablesRepository;
import mg.itu.rh.services.ProduitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping(path = "/produits")
public class ProduitController {
    ProduitService produitService;

    @Autowired
    TablesRepository tablesRepository;
    @Autowired
    public ProduitController(ProduitService produitService) {
        this.produitService = produitService;
    }


    @GetMapping("/form")
    public String newProduitPage(@RequestParam(value = "id", required = false) Integer id, Model model){
        Produit p = (id != null) ? produitService.getProduitRepository().findById(id).orElse(new Produit()) : new Produit();
        List<Category> categoryList = produitService.getCategoryRepository().findAll();

        model.addAttribute("categories", categoryList);
        model.addAttribute("produit", p);

        return "backoffice/formulaire/produit-form";
    }

    @GetMapping
    public String listProduitsPage(Model model){
        List<Produit> produits = produitService.getProduitRepository().findAll();

        model.addAttribute("produits", produits);
        return "backoffice/produit-list";
    }

    @PostMapping
    public String saveProduit(
            @Valid
            @ModelAttribute("produit")Produit produit, BindingResult bindingResult, Model model)
    {
        if (bindingResult.hasErrors()){
            List<Category> categoryList = produitService.getCategoryRepository().findAll();
            model.addAttribute("categories", categoryList);

            return "backoffice/formulaire/produit-form";
        }

        produitService.save(produit);
        return "redirect:/produits";
    }

    @GetMapping("/delete/{id}")
    public String deleteProduit(@PathVariable("id") Integer id){
        produitService.deleteById(id);
        return "redirect:/produits";
    }


    @GetMapping("/menu-du-jour")
    public String menuDuJour(Model model){
        try {
            model.addAttribute("produits", produitService.getProduits());
            model.addAttribute("tables", tablesRepository.findAll());
            model.addAttribute("commande", new Commande());
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
        }
        return "frontOffice/produit";
    }
}
