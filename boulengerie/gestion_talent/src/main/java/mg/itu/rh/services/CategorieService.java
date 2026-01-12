package mg.itu.rh.services;

import mg.itu.rh.models.categorie.Category;
import mg.itu.rh.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategorieService {
    CategoryRepository categoryRepository;

    @Autowired
    public CategorieService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }


    public Category save(Category c){
        return categoryRepository.save(c);
    }
    public void delete(Integer id){
        categoryRepository.deleteById(id);
    }
    public List<Category> getAll(){
        return categoryRepository.findAll();
    }
    public Category getById(Integer id){
        return categoryRepository.findById(id).orElseThrow();
    }
}
