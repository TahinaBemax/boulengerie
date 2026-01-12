package mg.itu.rh.controllers;

import jakarta.validation.Valid;
import mg.itu.rh.models.recette.Recette;
import mg.itu.rh.services.RecetteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping(path = "/recettes")
public class RecetteController {
    RecetteService recetteService;
    @Autowired
    public RecetteController(RecetteService recetteService) {
        this.recetteService = recetteService;
    }


    @GetMapping("/form")
    public String formRecettePage(@RequestParam(value = "id", required = false) Integer id, Model model){
        Recette r = (id != null) ? recetteService.getById(id) : new Recette();

        model.addAttribute("recette", r);
        model.addAttribute("ingredients", recetteService.getIngredients());
        model.addAttribute("produits", recetteService.getProduits());

        return "backoffice/formulaire/recette-form";
    }

    @GetMapping()
    public String listRecettePage(Model model){
        model.addAttribute("recettes", recetteService.getRecettes());
        return "backoffice/recette-list";
    }
    @PostMapping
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
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Integer id){
        recetteService.delete(id);

        return "redirect:/recettes";
    }
}
