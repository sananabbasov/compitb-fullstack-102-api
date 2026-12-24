package az.itbrains.compitb.repositories;

import az.itbrains.compitb.models.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findTop4ByDeleteFalseAndFeaturedTrueOrderByIdDesc();
    List<Product> findTop4ByDeleteFalseOrderByIdDesc();
    List<Product> findTop4ByDeleteFalseAndTrendTrueOrderByIdDesc();

    Product findByBarcodeIgnoreCase(String barcode);
}
