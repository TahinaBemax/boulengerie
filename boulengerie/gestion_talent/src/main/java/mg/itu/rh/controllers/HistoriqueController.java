package mg.itu.rh.controllers;

import jakarta.validation.Valid;
import mg.itu.rh.models.vente.Vente;
import mg.itu.rh.repository.*;
import mg.itu.rh.services.HistoriqueService;
import mg.itu.rh.services.VenteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/historiquePrix")
public class HistoriqueController {
    @Autowired
    HistoriqueService historiqueService;
    @Autowired
    ProduitRepository produitRepository;


    @GetMapping
    public String getPageVente(@RequestParam(value = "idProduit", required = false) Integer idProduit,
                               @RequestParam(value = "fin", required = false) String fin,
                               @RequestParam(value = "debut", required = false) String debut,
                               Model model)
    {
        try {
            model.addAttribute("historiques", historiqueService.getFiltreResultat(idProduit, debut, fin));
            model.addAttribute("fin", fin);
            model.addAttribute("debut", debut);

            model.addAttribute("idProduit", idProduit);
            model.addAttribute("produits", produitRepository.findAll());

        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
        }
        return "backoffice/Historique";

    }


}
