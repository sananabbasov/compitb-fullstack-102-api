package az.itbrains.compitb.payloads;


import lombok.*;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpStatus;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ApiPayload<T> {
    boolean success;
    String message;
    T data;

    public ApiPayload(boolean success, T data) {
        this.success = success;
        this.data = data;
    }

    public ApiPayload(boolean success, String message) {
        this.message = message;
        this.success = success;
        this.data = null;
    }
}
