package az.itbrains.compitb.dtos.brand;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor
public class BrandHomeDTO {
    Long id;
    String name;
    String description;
}
