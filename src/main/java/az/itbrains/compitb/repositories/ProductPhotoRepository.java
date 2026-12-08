package az.itbrains.compitb.repositories;

import az.itbrains.compitb.models.ProductPhoto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductPhotoRepository extends JpaRepository<ProductPhoto, Long> {
}
