package mg.itu.rh.services;

import mg.itu.rh.models.commande.Commande;
import mg.itu.rh.repository.CommandeRepository;
import mg.itu.rh.repository.ProduitRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CommandeServices {
    CommandeRepository commandeRepository;
    ProduitRepository produitRepository;
    ProductionService productionService;

    @Autowired
    public CommandeServices(CommandeRepository commandeRepository, ProduitRepository produitRepository) {
        this.commandeRepository = commandeRepository;
        this.produitRepository = produitRepository;
    }

    public Commande ajoutePanier(Integer idProduit, int qte) throws Exception {
        int reste = productionService.getReste(idProduit);

        if (reste < qte)
            throw new Exception("Stock insuffisant");

        Commande c = new Commande();
        return c;
    }
}
