package az.itbrains.compitb.dtos.productPhoto;


import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ProductPhotoDTO {

    Long id;
    String alt;
    String url;
}
