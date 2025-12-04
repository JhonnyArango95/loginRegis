package com.tallerpro.tallerproapi.config;

import com.tallerpro.tallerproapi.service.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.lang.NonNull;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component // Le dice a Spring que esta es una clase que debe gestionar (un Bean)
@RequiredArgsConstructor // Crea un constructor para inyectar las dependencias 'final'
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtService jwtService;

    // Este es un servicio de Spring Security que usaremos
    // para cargar al usuario desde la BD
    private final UserDetailsService userDetailsService;

    @Override
    protected void doFilterInternal(
            @NonNull HttpServletRequest request,
            @NonNull HttpServletResponse response,
            @NonNull FilterChain filterChain
    ) throws ServletException, IOException {

        // 1. Obtener el header 'Authorization'
        final String authHeader = request.getHeader("Authorization");


        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return; // Salimos del método
        }

        // 3. Extraer el token (empieza después de "Bearer ")
        final String jwt = authHeader.substring(7);

        // 4. Extraer el email (username) del token usando el JwtService
        final String userEmail = jwtService.extractUsername(jwt);

        // 5. Si tenemos email Y el usuario no está "autenticado" en el contexto actual
        if (userEmail != null && SecurityContextHolder.getContext().getAuthentication() == null) {

            // 6. Cargar los detalles del usuario desde la BD
            UserDetails userDetails = this.userDetailsService.loadUserByUsername(userEmail);

            // 7. Validar el token contra los detalles del usuario
            if (jwtService.isTokenValid(jwt, userDetails)) {

                // 8. ¡El token es válido! Creamos un "ticket" de autenticación
                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                        userDetails,
                        null, // No necesitamos credenciales (password) aquí
                        userDetails.getAuthorities()
                );

                authToken.setDetails(
                        new WebAuthenticationDetailsSource().buildDetails(request)
                );

                // 9. "Autenticamos" al usuario para esta petición
                SecurityContextHolder.getContext().setAuthentication(authToken);
            }
        }

        // 10. Pasamos al siguiente filtro en la cadena
        filterChain.doFilter(request, response);
    }
}