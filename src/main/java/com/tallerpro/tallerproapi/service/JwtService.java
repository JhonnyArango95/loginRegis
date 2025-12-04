package com.tallerpro.tallerproapi.service;

import com.tallerpro.tallerproapi.domain.user.Usuario;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts; // <-- Importante
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets; // <-- Importante
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import org.springframework.security.core.userdetails.UserDetails;

@Service
public class JwtService {

    @Value("${app.jwt.secret}")
    private String SECRET_KEY;

    @Value("${app.jwt.expiration-ms}")
    private long EXPIRATION_TIME;

    /**
     * Genera un token JWT para un usuario.
     */
    public String generateToken(Usuario usuario) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("nombre", usuario.getNombre());

        return buildToken(claims, usuario.getEmail());
    }

    //
    // --- NUEVA SINTAXIS (Corrige los 'deprecated') ---
    //
    private String buildToken(Map<String, Object> claims, String subject) {
        Date now = new Date();
        Date expirationDate = new Date(now.getTime() + EXPIRATION_TIME);

        return Jwts.builder()
                .claims(claims) // .setClaims() -> .claims()
                .subject(subject) // .setSubject() -> .subject()
                .issuedAt(now) // .setIssuedAt() -> .issuedAt()
                .expiration(expirationDate) // .setExpiration() -> .expiration()
                .signWith(getSignInKey()) // <-- Nueva forma de firmar
                .compact();
    }

    // --- Métodos para validar el token ---

    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    public boolean isTokenValid(String token, UserDetails userDetails) {
        final String username = extractUsername(token);
        // Usamos getUsername() porque en nuestro SecurityConfig,
        // definimos que el "username" de UserDetails es el email.
        return (username.equals(userDetails.getUsername())) && !isTokenExpired(token);
    }

    private boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    private Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    private <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    //
    // --- NUEVA SINTAXIS (Corrige el 'parserBuilder' y 'parseClaimsJws') ---
    //
    private Claims extractAllClaims(String token) {
        return Jwts.parser() // <-- No es 'parserBuilder'
                .verifyWith(getSignInKey()) // <-- Nueva forma de verificar
                .build()
                .parseSignedClaims(token) // <-- No es 'parseClaimsJws'
                .getPayload(); // <-- No es 'getBody'
    }

    /**
     * Obtiene la SecretKey (en formato de objeto)
     */
    private SecretKey getSignInKey() {
        // Esta es la versión que usa UTF-8 (correcta para tu clave)
        byte[] keyBytes = SECRET_KEY.getBytes(StandardCharsets.UTF_8);
        return Keys.hmacShaKeyFor(keyBytes);
    }
}