package mg.itu.rh.controllers;

import jakarta.validation.Valid;
import mg.itu.rh.dto.ResultatCommissionVendeur;
import mg.itu.rh.models.categorie.Category;
import mg.itu.rh.models.personne.Vendeur;
import mg.itu.rh.models.recette.Recette;
import mg.itu.rh.repository.ProduitRepository;
import mg.itu.rh.repository.SexeRepository;
import mg.itu.rh.services.ClientServices;
import mg.itu.rh.services.VendeurService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@Controller
@RequestMapping("/vendeurs")
public class VendeurController {
    @Autowired
    VendeurService vendeurService;

    @Autowired
    ProduitRepository produitRepository;
    @Autowired
    SexeRepository sexeRepository;
    @GetMapping("/form")
    public String pageInsertionVendeur(@RequestParam(value = "id", required = false) Integer id, Model model){
        try {
            Vendeur i = (id != null) ? vendeurService.getById(id) : new Vendeur() ;
            model.addAttribute("vendeur",i);
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
        }
        return "backoffice/formulaire/vendeurForm";
    }
    @PostMapping()
    public String save(
            @Valid
            @ModelAttribute("vendeur") Vendeur c, BindingResult bindingResult, Model model){
        if (bindingResult.hasErrors()) {
            return "backoffice/formulaire/vendeurForm";
        }

        try {
            vendeurService.save(c);
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
        }
        return "redirect:/vendeurs";
    }

    @GetMapping()
    public String listeVendeur(Model model){
        try {
            List<Vendeur> i = vendeurService.getByAll();
            model.addAttribute("vendeurs",i);
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
        }
        return "backoffice/liste_vendeur";
    }
    @GetMapping("/commission")
    public String getPageVente(@RequestParam(value = "debut", required = false) String debut,
                               @RequestParam(value = "idSexe", required = false) Integer idSexe,
                               @RequestParam(value = "fin", required = false) String fin, Model model)
    {
        try {
            model.addAttribute("debut", debut);
            model.addAttribute("fin", fin);
            model.addAttribute("idSexe", idSexe);
            model.addAttribute("sexes", sexeRepository.findAll());

            List<ResultatCommissionVendeur> totalCommission = vendeurService.getTotalCommission(idSexe, debut, fin);
            model.addAttribute("vendeurs", totalCommission);
            model.addAttribute("sommes", VendeurService.getSommeParSexe(totalCommission));
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
        }
        return "backoffice/commission";
    }

/*    @PostMapping
    public String saveRecette(
            @Valid
            @ModelAttribute("recette") Recette recette, BindingResult bindingResult, Model model
    ){
        if (bindingResult.hasErrors()){
            model.addAttribute("ingredients", recetteService.getIngredients());
            model.addAttribute("produits", recetteService.getProduits());

            return "backoffice/formulaire/recette-form";
        }

        recetteService.addRecette(recette);

        return "redirect:/recettes";
    }*/

}
