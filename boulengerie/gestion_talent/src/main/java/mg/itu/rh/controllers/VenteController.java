package mg.itu.rh.controllers;

import jakarta.validation.Valid;
import mg.itu.rh.models.vente.Vente;
import mg.itu.rh.repository.*;
import mg.itu.rh.services.VenteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.Banner;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/ventes")
public class VenteController {
    @Autowired
    VenteService venteService;
    @Autowired
    CategoryRepository categoryRepository;
    @Autowired
    SousCategorieRepository sousCategorieRepository;
    @Autowired
    ProduitRepository produitRepository;
    @Autowired
    ClientRepository clientRepository;
    @Autowired
    VendeurRepository vendeurRepository;

    @GetMapping
    public String getPageVente(@RequestParam(value = "sousCategoryId", required = false) Integer sousCategoryId,
                               @RequestParam(value = "categorieId", required = false) Integer categorieId, Model model)
    {
        try {
            model.addAttribute("ventes", venteService.getFiltreResultat(categorieId,sousCategoryId));
            model.addAttribute("categories", categoryRepository.findAll());
            model.addAttribute("sousCategories", sousCategorieRepository.findAll());

            model.addAttribute("sousCategoryId", sousCategoryId);
            model.addAttribute("categorieId", categorieId);
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
        }
        return "backoffice/vente";

    }

    @GetMapping("/form")
    public String formPage(Model model){
        try {
            model.addAttribute("produits", produitRepository.findAll() );
            model.addAttribute("clients", clientRepository.findAll());
            model.addAttribute("vendeurs", vendeurRepository.findAll());
            model.addAttribute("vente", new Vente() );
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
        }
        return "backoffice/formulaire/vente-form";
    }
    @PostMapping("/save")
    public String save(
            @Valid
            @ModelAttribute("vente") Vente vente,
            BindingResult bindingResult, Model model)
    {
        try {
            if (bindingResult.hasErrors()){
                model.addAttribute("produits", produitRepository.findAll() );
                model.addAttribute("clients", clientRepository.findAll());
                model.addAttribute("vendeurs", vendeurRepository.findAll());
                return "backoffice/formulaire/vente-form";
            }

            vente.setPrixUnitaire(vente.getProduit().getPrix());
            venteService.create(vente);
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
        }
        return "redirect:/ventes";
    }
}
