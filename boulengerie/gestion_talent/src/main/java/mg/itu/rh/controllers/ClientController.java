package mg.itu.rh.controllers;

import mg.itu.rh.repository.ProduitRepository;
import mg.itu.rh.services.ClientServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.text.SimpleDateFormat;
import java.util.Date;

@Controller
@RequestMapping("/clients")
public class ClientController {
    @Autowired
    ClientServices clientServices;

    @Autowired
    ProduitRepository produitRepository;

    @GetMapping
    public String getPageVente(@RequestParam(value = "date", required = false) String date,
                               @RequestParam(value = "produitId", required = false) Integer produitId, Model model)
    {
        try {
            Date d = new Date();
            SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");

            if (date != null && !date.isEmpty()){
                d = formatter.parse(date);
            }

            model.addAttribute("clients", clientServices.getClientsByProduitAndDateAchat(produitId, d));
            model.addAttribute("produits", produitRepository.findAll());
            model.addAttribute("date", formatter.format(d));
            model.addAttribute("produitId", produitId);

        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
        }
        return "backoffice/client";
    }

/*    @GetMapping
    public String getPageVente(@RequestParam(value = "date", required = false) String date, Model model)
    {
        try {
            Date d = new Date();
            if (date != null){
                SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
                d = formatter.parse(date);
            }

            model.addAttribute("clients", clientServices.GetClientByDateAchat(d));
            model.addAttribute("date", date);

        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
        }
        return "backoffice/client";
    }*/
}
