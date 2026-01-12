package mg.itu.rh.services;

import jakarta.persistence.Tuple;
import mg.itu.rh.dto.ResultatCommissionVendeur;
import mg.itu.rh.models.personne.Sexe;
import mg.itu.rh.models.personne.Vendeur;
import mg.itu.rh.repository.SexeRepository;
import mg.itu.rh.repository.VendeurRepository;
import mg.itu.rh.repository.VenteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

@Service
public class VendeurService {
    @Autowired
    VendeurRepository vendeurRepository;
    @Autowired
    VenteRepository venteRepository;

    @Autowired
    SexeRepository sexeRepository;


    public List<ResultatCommissionVendeur> getTotalCommission(Integer sexeId, String debut, String fin) throws Exception {
        try {
            List<ResultatCommissionVendeur> vendeurs = new ArrayList<>();
            List<Vendeur> vendeurList = vendeurRepository.findAll();
            SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
            Date date_debut = null;
            Date date_fin = null;

            if (debut != null && !debut.isEmpty()){
                date_debut = formatter.parse(debut);
                if (fin == null || fin.isEmpty()){
                    date_fin = date_debut;
                }
            }

            if (fin != null && !fin.isEmpty()){
                date_fin = formatter.parse(fin);
                if (debut == null || fin.isEmpty()){
                    date_debut = formatter.parse(fin);

                }
            }


            if(date_debut != null && sexeId != null){
                List<Tuple> commissions = vendeurRepository.sommeCommissionGroupbySexeEntreDate(date_debut, date_fin);

                for (Tuple commission : commissions) {
                    if (commission.get("sexe_id").equals(sexeId)){
                        for (Vendeur vendeur : vendeurList) {
                            if (vendeur.getId() == commission.get("vendeur_id")){
                                vendeurs.add(new ResultatCommissionVendeur(vendeur, (Double) commission.get("commission")));
                                break;
                            }
                        }
                    }
                }

            }
            else if (date_debut != null) {
                List<Tuple> commissions = vendeurRepository.sommeCommissionGroupbySexeEntreDate(date_debut, date_fin);

                for (Tuple commission : commissions) {
                    for (Vendeur vendeur : vendeurList) {
                        if (vendeur.getId() == commission.get("vendeur_id")){
                            vendeurs.add(new ResultatCommissionVendeur(vendeur, (Double) commission.get("commission")));
                            break;
                        }
                    }
                }
            }
            else if (sexeId != null) {
                List<Tuple> commissions = vendeurRepository.sommeCommissionGroupbySexeEtVendeur();

                for (Tuple commission : commissions) {
                    if (commission.get("sexe_id").equals(sexeId)) {
                        for (Vendeur vendeur : vendeurList) {
                            if (vendeur.getId() == commission.get("vendeur_id")) {
                                vendeurs.add(new ResultatCommissionVendeur(vendeur, (Double) commission.get("commission")));
                                break;
                            }
                        }
                    }
                }
            } else {
                List<Tuple> commissions = vendeurRepository.sommeCommissionGroupbySexeEtVendeur();

                for (Tuple commission : commissions) {
                    for (Vendeur vendeur : vendeurList) {
                        if (vendeur.getId() == commission.get("vendeur_id")){
                            vendeurs.add(new ResultatCommissionVendeur(vendeur, (Double) commission.get("commission")));
                            break;
                        }
                    }
                }
            }
            return vendeurs;
        } catch (ParseException e) {
            throw new Exception(e);
        }
    }

    public static Map<String, Double> getSommeParSexe(List<ResultatCommissionVendeur> vendeurs){
        Map<String, Double> somme = new HashMap<>();
        double sommeHomme = 0;
        double sommeFemme = 0;
        for (ResultatCommissionVendeur vendeur : vendeurs) {
            if (vendeur.getVendeur().getSexe().getSexe().equalsIgnoreCase("homme")){
                sommeHomme += vendeur.getCommission();
            } else {
                sommeFemme += vendeur.getCommission();
            }
        }
        somme.put("homme", sommeHomme);
        somme.put("femme", sommeFemme);

        return somme;
    }

/*
    public List<Vendeur> getTotalCommission(Integer id, String debut, String fin) throws Exception {
        try {
            List<Vendeur> vendeurs = new ArrayList<>();
            SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");

            if( debut != null && fin != null && !debut.isEmpty() && !fin.isEmpty()){
                Date date_debut = formatter.parse(debut);
                Date date_fin = formatter.parse(fin);

                if (id == null) {
                    vendeurs = vendeurRepository.findAllBetweenDate(date_debut, date_fin);
                    for (Vendeur vendeur : vendeurs) {
                        vendeur.setVentes(venteRepository.findAllBetweenDate(date_debut, date_fin, vendeur.getSexe().getId()));
                    }
                } else{
                    vendeurs = vendeurRepository.findAllBySexeAndBetweenDate(id, date_debut, date_fin);
                    for (Vendeur vendeur : vendeurs) {
                        vendeur.setVentes(venteRepository.findAllBetweenDate(date_debut, date_fin, vendeur.getSexe().getId()));
                    }
                }

            } else if (debut != null && !debut.isEmpty() ) {
                Date date_debut = formatter.parse(debut);
                if (id == null){
                    vendeurs = vendeurRepository.findAllBetweenDate(date_debut,date_debut);
                    for (Vendeur vendeur : vendeurs) {
                        vendeur.setVentes(venteRepository.findAllBetweenDate(date_debut, date_debut, vendeur.getSexe().getId()));
                    }
                }else {
                    vendeurs = vendeurRepository.findAllBySexeAndBetweenDate(id, date_debut, date_debut);
                    for (Vendeur vendeur : vendeurs) {
                        vendeur.setVentes(venteRepository.findAllBetweenDate(date_debut, date_debut, vendeur.getSexe().getId()));
                    }
                }
            }
            else if (fin != null && !fin.isEmpty() ) {
                Date date_fin = formatter.parse(fin);
                if (id == null) {
                    vendeurs = vendeurRepository.findAllBetweenDate(date_fin, date_fin);
                    for (Vendeur vendeur : vendeurs) {
                        vendeur.setVentes(venteRepository.findAllBetweenDate(date_fin, date_fin, vendeur.getSexe().getId()));
                    }
                } else {
                    vendeurs = vendeurRepository.findAllBySexeAndBetweenDate(id, date_fin, date_fin);
                    for (Vendeur vendeur : vendeurs) {
                        vendeur.setVentes(venteRepository.findAllBetweenDate(date_fin, date_fin, vendeur.getSexe().getId()));
                    }
                }
            } else if (id != null) {
                vendeurs = vendeurRepository.findAllBySexe(id);
                for (Vendeur vendeur : vendeurs) {
                    vendeur.setVentes(venteRepository.findAllBySexe(vendeur.getSexe().getId()));
                }
            } else {
                vendeurs = vendeurRepository.findAll();
            }
            return vendeurs;
        } catch (ParseException e) {
            throw new Exception(e);
        }
    }
*/

    public Vendeur save(Vendeur vendeur) {
        return vendeurRepository.save(vendeur);
    }

    public Vendeur getById(Integer id) {
        return vendeurRepository.findById(id).orElseThrow();
    }

    public List<Vendeur> getByAll() {
        return vendeurRepository.findAll();
    }
}
