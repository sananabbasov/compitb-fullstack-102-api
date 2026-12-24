package az.itbrains.compitb.models;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.ColumnDefault;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@Table(name = "products")
@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Column(length = 50, nullable = false)
    String name;

    @Column(length = 500, nullable = false)
    String description;

    @Column(precision = 10, scale =  2, nullable = false)
    BigDecimal price;

    @Column(precision = 10, scale =  2, nullable = false)
    BigDecimal discountPrice;

//    @Column(columnDefinition = "boolean default false")
//    boolean isNew;

    @Column(columnDefinition = "int default 0")
    int quantity;

    @Column(length = 13, nullable = false, unique = true)
    String barcode;

    @ManyToOne
    Brand brand;

    @Column(columnDefinition = "boolean default false")
    boolean delete;

    @Column(columnDefinition = "boolean default false")
    boolean featured;

    @Column(columnDefinition = "boolean default false")
    boolean trend;


    @ManyToMany
    List<Category> categories = new ArrayList<>();

    @OneToMany(mappedBy = "product")
    List<ProductPhoto> productPhotos = new ArrayList<>();

}
