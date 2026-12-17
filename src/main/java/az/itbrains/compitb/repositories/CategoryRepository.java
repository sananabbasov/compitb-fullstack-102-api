package az.itbrains.compitb.repositories;

import az.itbrains.compitb.models.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    Category findByNameIgnoreCase(String name);
    List<Category> findByDeletedFalse();
    List<Category> findTop4ByOrderByIdDesc();
    List<Category> findTop4ByDeletedFalseOrderByIdDesc();
    List<Category> findTop6ByDeletedFalseAndNavbarTrueOrderByIndexAsc();
}
