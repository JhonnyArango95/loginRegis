package com.tallerpro.tallerproapi.dto.auth;

// Este DTO es la respuesta exitosa del /login
public record AuthResponse(
        String token
) {
}