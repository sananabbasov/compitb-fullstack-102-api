package az.itbrains.compitb.dtos.category;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CategoryUpdateDTO {
    String name;
    String icon;
    String photoUrl;
    boolean navbar;
    boolean deleted;
    int index;
}
