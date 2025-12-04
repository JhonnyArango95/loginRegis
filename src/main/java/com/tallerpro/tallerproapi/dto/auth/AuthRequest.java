package com.tallerpro.tallerproapi.dto.auth;

// Usamos Java 17+ Records para DTOs inmutables, es más limpio que una clase.
// Si no usas Records, puedes usar una clase normal con @Getter, @Setter.
// ¡Asegúrate de agregar las validaciones!
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AuthRequest(
        @NotBlank(message = "El nombre no puede estar vacío")
        String nombre,

        @NotBlank(message = "El email no puede estar vacío")
        @Email(message = "El formato del email no es válido")
        String email,

        @NotBlank(message = "La contraseña no puede estar vacía")
        @Size(min = 8, message = "La contraseña debe tener al menos 8 caracteres")
        String password
) {
}