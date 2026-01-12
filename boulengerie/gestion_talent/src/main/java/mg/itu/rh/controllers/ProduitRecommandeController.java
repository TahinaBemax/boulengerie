package mg.itu.rh.controllers;

import jakarta.validation.Valid;
import mg.itu.rh.models.categorie.Category;
import mg.itu.rh.models.commande.Commande;
import mg.itu.rh.models.produit.Produit;
import mg.itu.rh.models.produit.ProduitRecommande;
import mg.itu.rh.repository.TablesRepository;
import mg.itu.rh.services.ProductionService;
import mg.itu.rh.services.ProduitRecommandeService;
import mg.itu.rh.services.ProduitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Controller
@RequestMapping(path = "/produit_recommandes")
public class ProduitRecommandeController {
    @Autowired
    ProduitRecommandeService produitRecommandeService;

    @Autowired
    ProduitService produitService;

    @GetMapping("/form")
    public String newProduitPage(@RequestParam(value = "id", required = false) Integer id, Model model){
        List<Produit> p =  produitService.getProduits();
        ProduitRecommande pr = (id != null) ? produitRecommandeService.getById(id) : new ProduitRecommande();

        model.addAttribute("pr", pr);
        model.addAttribute("produits", p);

        return "backoffice/formulaire/recommande";
    }

    @GetMapping
    public String listProduitsPage(@RequestParam(value = "date", required = false)LocalDate date,
                                   @RequestParam(value = "onlyYear", required = false) Integer onlyYear, Model model){
        List<ProduitRecommande> p = new ArrayList<>();
        model.addAttribute("date", new Date());
        model.addAttribute("tous", onlyYear);
        if (date == null){
            p = produitRecommandeService.getList();
        } else {
            model.addAttribute("date", date);
            if(onlyYear == 0) {
                p = produitRecommandeService.getListProduitRecommandeParDate(date);
            } else {
                p = produitRecommandeService.getListProduitRecommandeParAnnee(date);
            }
        }

        model.addAttribute("produits", p);
        return "backoffice/produitRecommande-list";
    }

    @PostMapping("/save")
    public String saveProduit(
            @Valid
            @ModelAttribute("pr")
            ProduitRecommande produit, BindingResult bindingResult, Model model)
    {
        try {
            if (bindingResult.hasErrors()){
                List<Produit> p = produitService.getProduits();
                model.addAttribute("produits", p);

                return "backoffice/formulaire/recommande";
            }

            produitRecommandeService.save(produit);
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            List<Produit> p = produitService.getProduits();
            model.addAttribute("produits", p);

            return "backoffice/formulaire/recommande";
        }
        return "redirect:/produit_recommandes";
    }

    @GetMapping("/delete/{id}")
    public String deleteProduit(@PathVariable("id") Integer id){
        produitRecommandeService.deleteById(id);
        return "backoffice/produitRecommande-list";
    }

}
