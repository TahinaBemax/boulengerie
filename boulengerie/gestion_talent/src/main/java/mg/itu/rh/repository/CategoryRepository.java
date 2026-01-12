package mg.itu.rh.repository;

import mg.itu.rh.models.categorie.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Integer> {
}
