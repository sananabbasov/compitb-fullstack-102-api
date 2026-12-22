package az.itbrains.compitb.dtos.product;


import az.itbrains.compitb.dtos.brand.BrandDTO;
import az.itbrains.compitb.validators.abstracts.Sku;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ProductDashboardDTO {

    Long id;
    String name;
    BigDecimal price;
    BigDecimal discountPrice;
    int quantity;
    String barcode;
    BrandDTO brand;
    boolean isNew;
    boolean delete;
}
