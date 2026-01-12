package mg.itu.rh.controllers;

import jakarta.validation.Valid;
import mg.itu.rh.models.categorie.Category;
import mg.itu.rh.services.CategorieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/categories")
public class CategorieController {
    CategorieService categorieService;

    @Autowired
    public CategorieController(CategorieService categorieService) {
        this.categorieService = categorieService;
    }

    @GetMapping("/form")
    public String formCategorie(@RequestParam(value = "id", required = false) Integer id, Model model){
        Category i = (id != null) ? categorieService.getById(id) : new Category() ;
        model.addAttribute("category",i);
        return "backoffice/formulaire/categorieForm";
    }

    @GetMapping
    public String listCategorie(Model model){
        model.addAttribute("c",categorieService.getAll());
        return "backoffice/list-category";
    }

    @PostMapping
    public String save(
            @Valid
            @ModelAttribute("categorie") Category c, BindingResult bindingResult, Model model){
        if (bindingResult.hasErrors()) {
            return "backoffice/formulaire/categorieForm";
        }

        try {
            categorieService.save(c);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return "redirect:backoffice/list-category";
    }
}
