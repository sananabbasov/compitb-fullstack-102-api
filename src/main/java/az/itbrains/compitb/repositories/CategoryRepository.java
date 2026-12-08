package az.itbrains.compitb.repositories;

import az.itbrains.compitb.models.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
