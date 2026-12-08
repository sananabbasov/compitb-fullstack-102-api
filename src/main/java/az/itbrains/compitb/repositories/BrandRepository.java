package az.itbrains.compitb.repositories;

import az.itbrains.compitb.models.Brand;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BrandRepository extends JpaRepository<Brand, Long> {

    Brand findByNameInIgnoreCase(String name); // select * from brands where name = ?

}
