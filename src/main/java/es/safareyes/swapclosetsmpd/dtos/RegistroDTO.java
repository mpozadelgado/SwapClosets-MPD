package es.safareyes.swapclosetsmpd.dtos;

import es.safareyes.swapclosetsmpd.validaciones.MayorDe16;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record RegistroDTO(

        @NotBlank(message = "El nombre de usuario es obligatorio")
        @Size(max = 30, message = "El nombre de usuario no puede tener más de 30 caracteres")
        String username,

        @NotBlank(message = "El email es obligatorio")
        @Email(message = "El email no tiene un formato válido")
        String email,

        @NotBlank(message = "La contraseña es obligatoria")
        @Size(min = 6, message = "La contraseña debe tener al menos 6 caracteres")
        String password,

        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 50, message = "El nombre no puede tener más de 50 caracteres")
        String nombre,

        @Size(max = 50, message = "El primer apellido no puede tener más de 50 caracteres")
        String apellido1,

        @NotNull(message = "La fecha de nacimiento es obligatoria")
        @MayorDe16
        LocalDate fechaNacimiento
) {
}
