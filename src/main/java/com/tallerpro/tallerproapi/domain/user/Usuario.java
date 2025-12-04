package com.tallerpro.tallerproapi.domain.user;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;

@Entity(name = "Usuario") // Nombre de la entidad para JPA, Le dicen a Spring Data JPA que esta clase está vinculada a la tabla usuarios.
@Table(name = "usuarios") // Nombre de la tabla real en MySQL
@Getter // Son de Lombok y crean los métodos getId(), setEmail(), setNombre(), etc. por nosotros.
@Setter //Son de Lombok y crean los métodos getId(), setEmail(), setNombre(), etc. por nosotros.
@NoArgsConstructor
@AllArgsConstructor
public class Usuario {

    @Id//Marcan la llave primaria y le dicen que es auto-incremental.
    @GeneratedValue(strategy = GenerationType.IDENTITY) //Marcan la llave primaria y le dicen que es auto-incremental.
    private Long id;

    @Column(nullable = false) //Vincula un campo Java a una columna de la base de datos. Es crucial para password_hash y fecha_creacion.
    private String nombre;

    @Column(nullable = false, unique = true)
    private String email;

    // Vinculamos al nombre exacto de la columna que creamos en DataGrip
    @Column(name = "password_hash", nullable = false)
    private String passwordHash;

    // Esta anotación se encarga de poner la fecha automáticamente
    @CreationTimestamp//Rellena automáticamente la fecha al crear un usuario.
    @Column(name = "fecha_creacion", updatable = false)
    private Instant fechaCreacion;


}