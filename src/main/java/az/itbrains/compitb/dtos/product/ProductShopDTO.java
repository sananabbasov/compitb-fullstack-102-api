package az.itbrains.compitb.dtos.product;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ProductShopDTO {
    Long id;
    String name;
    BigDecimal price;
    BigDecimal discountPrice;
    String photoUrl;
    boolean featured;
    boolean isNew;
}
