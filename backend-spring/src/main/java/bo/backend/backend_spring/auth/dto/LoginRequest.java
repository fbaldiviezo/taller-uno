package bo.backend.backend_spring.auth.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record LoginRequest(
        @NotBlank(message = "El usuario es obligatorio") @Size(max = 10, message = "El login no puede exceder de 10 carácteres") String login,

        @NotBlank(message = "La contraseña es obligatoria") String password) {

}
