package mg.itu.rh.controllers;


import jakarta.validation.Valid;
import mg.itu.rh.models.Ingredient;
import mg.itu.rh.services.IngredientService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping(path = "/ingredients")
public class IngredientController {

    IngredientService ingredientService;

    public IngredientController(IngredientService ingredientService) {
        this.ingredientService = ingredientService;
    }

    //------- SERVICE HANDLER --------------
    @PostMapping()
    public String save(
            @Valid
            @ModelAttribute("ingredient") Ingredient ingredient,
            BindingResult bindingResult,
            Model model)
    {
        if (bindingResult.hasErrors()) {
            return "backoffice/form-ingredient";
        }

        try {
            ingredientService.save(ingredient);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return "redirect:backoffice/list-ingredient";
    }

    //------- xxxx xxxxxxx xxxx --------------




    //-----------  VIEWS HANDLER  --------------
    @GetMapping("/form")
    public String formIngredient(@RequestParam(value = "id", required = false) Integer id, Model model) {
        Ingredient i = (id != null) ? ingredientService.findById(id) : new Ingredient() ;

        model.addAttribute("ingredient", i);
        return "backoffice/form-ingredient";
    }

    @GetMapping()
    public String listIngredient(Model model) {
        model.addAttribute("ingredients", ingredientService.findAll());
        return "backoffice/list-ingredient";
    }


    @GetMapping("/delete/{id}")
    public String deleteIngredient(@PathVariable("id") Integer id) {
        ingredientService.delete(id);
        return "redirect:backoffice/list-ingredient";
    }
}
