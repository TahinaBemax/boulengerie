package mg.itu.rh.repository;

import mg.itu.rh.models.personne.Sexe;
import mg.itu.rh.models.vente.Vente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Date;
import java.util.List;

public interface SexeRepository extends JpaRepository<Sexe, Integer> {

}
