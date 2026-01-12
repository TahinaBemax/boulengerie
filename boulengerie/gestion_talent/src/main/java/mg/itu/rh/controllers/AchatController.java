package mg.itu.rh.controllers;

import jakarta.validation.Valid;
import mg.itu.rh.models.achat.AchatIngredient;
import mg.itu.rh.services.AchatIngredientService;
import mg.itu.rh.services.IngredientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping(path = "/achat-ingredients")
public class AchatController {
    AchatIngredientService achatIngredientService;
    IngredientService ingredientService;

    @Autowired
    public AchatController(AchatIngredientService achatIngredientService, IngredientService ingredientService) {
        this.achatIngredientService = achatIngredientService;
        this.ingredientService = ingredientService;
    }



    @GetMapping("/form")
    public String formuAchatIngredientPage(Model model){
        model.addAttribute("ingredients", ingredientService.findAll());
        model.addAttribute("achatIngredient", new AchatIngredient());
        return "backoffice/formulaire/achat-ingredient-form";
    }

    @GetMapping
    public String listAchatIngredientPage(Model model){
        List<AchatIngredient> achats = achatIngredientService.getAchatIngredients();
        model.addAttribute("achats", achats);
        return "backoffice/achat-ingredient";
    }


    @PostMapping
    public String saveAchat(
            @Valid
            @ModelAttribute
            AchatIngredient achatIngredient, BindingResult bindingResult, Model model)
    {
        if (bindingResult.hasErrors()){
            model.addAttribute("ingredients", ingredientService.findAll());
            return "backoffice/formulaire/achat-ingredient-form";
        }

        achatIngredientService.save(achatIngredient);
        return "redirect:/achat-ingredients";
    }

    @GetMapping("delete/{id}")
    public String delete(@PathVariable("id") Integer id, Model model){
        achatIngredientService.delete(id);

        List<AchatIngredient> achats = achatIngredientService.getAchatIngredients();
        model.addAttribute("achats", achats);
        return "redirect:/achat-ingredients";
    }
}
