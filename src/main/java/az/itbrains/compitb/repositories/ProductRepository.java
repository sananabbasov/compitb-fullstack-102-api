package az.itbrains.compitb.repositories;

import az.itbrains.compitb.models.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
