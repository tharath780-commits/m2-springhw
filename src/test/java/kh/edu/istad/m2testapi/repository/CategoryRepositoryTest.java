package kh.edu.istad.m2testapi.repository;

import kh.edu.istad.m2testapi.model.Category;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Sort;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@SpringBootTest
public class CategoryRepositoryTest {

    @Autowired
    private CategoryRepository categoryRepository;


    @Test
    void testUpdateCategoryIcon() {
        Integer id = 1;
        String icon = "electronice.png";
        categoryRepository.updateCategoryIcon(id, icon);
    }

    @Test
    void testFilterCategories() {
        String name = "ele";
        Sort sort = Sort.by(Sort.Direction.DESC,"id", "name");
        List<Category> categories = categoryRepository.filterCategories(name, sort);
        categories.forEach(category -> {
            IO.println("Category found: " + category.getId() + " - " + category.getName());
        });
    }
}