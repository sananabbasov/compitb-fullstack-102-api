package az.itbrains.compitb.dtos.category;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CategoryNavDTO {
    Long id;
    String name;
    String icon;
}
