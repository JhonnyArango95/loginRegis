package com.tallerpro.tallerproapi.service;

import com.tallerpro.tallerproapi.domain.user.Usuario;
import com.tallerpro.tallerproapi.domain.user.UsuarioRepository;
import com.tallerpro.tallerproapi.dto.auth.AuthResponse;
import com.tallerpro.tallerproapi.dto.auth.LoginRequest;
import com.tallerpro.tallerproapi.dto.auth.RegisterRequest;
import lombok.RequiredArgsConstructor; // Asegúrate de que esto esté importado
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor // Esta anotación se encargará de inyectar los 'final'
public class AuthService {

    // Dependencia 1: El repositorio
    private final UsuarioRepository usuarioRepository;

    // Dependencia 2: El 'hasher'
    private final PasswordEncoder passwordEncoder;

    // ¡NUEVA Dependencia 3: El servicio de JWT!
    private final JwtService jwtService;


    /**
     * Lógica para el endpoint POST /api/auth/register
     */
    public void register(RegisterRequest request) {

        if (usuarioRepository.existsByEmail(request.email())) {
            throw new RuntimeException("El correo electrónico ya está en uso.");
        }

        String passwordHasheada = passwordEncoder.encode(request.password());

        Usuario nuevoUsuario = new Usuario();
        nuevoUsuario.setNombre(request.nombre());
        nuevoUsuario.setEmail(request.email());
        nuevoUsuario.setPasswordHash(passwordHasheada);

        usuarioRepository.save(nuevoUsuario);
    }

    /**
     * Lógica para el endpoint POST /api/auth/login
     */
    public AuthResponse login(LoginRequest request) {

        var usuario = usuarioRepository.findByEmail(request.email())
                .orElseThrow(() -> new RuntimeException("Credenciales inválidas"));

        if (!passwordEncoder.matches(request.password(), usuario.getPasswordHash())) {
            throw new RuntimeException("Credenciales inválidas");
        }

        // --- ¡AQUÍ ESTÁ EL CAMBIO! ---
        // Ya no devolvemos un token de prueba.
        // Usamos el JwtService para generar un token real basado en el usuario.
        String token = jwtService.generateToken(usuario);

        return new AuthResponse(token);
    }
}