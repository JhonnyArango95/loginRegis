package com.tallerpro.tallerproapi.controller;

import com.tallerpro.tallerproapi.dto.auth.AuthResponse;
import com.tallerpro.tallerproapi.dto.auth.LoginRequest;
import com.tallerpro.tallerproapi.dto.auth.RegisterRequest;
import com.tallerpro.tallerproapi.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController // Indica que esta clase es un controlador de API (devuelve JSON)
@RequestMapping("/api/auth") // Todas las rutas de esta clase empiezan con /api/auth
@RequiredArgsConstructor // Para inyectar el AuthService
public class AuthController {

    private final AuthService authService;

    /**
     * Endpoint: POST /api/auth/register
     */
    @PostMapping("/register")
    public ResponseEntity<String> register(@Valid @RequestBody RegisterRequest request) {
        authService.register(request);
        // @Valid activa las validaciones que pusimos en el DTO
        return ResponseEntity
                .status(HttpStatus.CREATED) // Devuelve un código 201 Created
                .body("Usuario registrado con éxito.");
    }

    /**
     * Endpoint: POST /api/auth/login
     */
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        // El servicio nos devuelve el DTO de respuesta con el token
        AuthResponse response = authService.login(request);
        return ResponseEntity.ok(response); // Devuelve un 200 OK con el JSON del token
    }
}