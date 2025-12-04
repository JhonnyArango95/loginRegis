package com.tallerpro.tallerproapi.dto.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

// Este DTO es solo para el endpoint /login
public record LoginRequest(
        @NotBlank(message = "El email no puede estar vacío")
        @Email
        String email,

        @NotBlank(message = "La contraseña no puede estar vacía")
        String password
) {
}