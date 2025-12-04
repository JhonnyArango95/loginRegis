package com.tallerpro.tallerproapi.domain.user;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    // Spring Data JPA es lo suficientemente inteligente para entender
    // que este método debe buscar en la columna 'email' de la tabla 'usuarios'.
    Optional<Usuario> findByEmail(String email);

    // También podemos verificar si un email ya existe de forma eficiente
    Boolean existsByEmail(String email);
}