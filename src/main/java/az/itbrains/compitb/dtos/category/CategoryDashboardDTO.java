package az.itbrains.compitb.dtos.category;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CategoryDashboardDTO {
    Long id;
    String name;
    String icon;
    String photoUrl;
    boolean deleted;
    boolean navbar;
}
