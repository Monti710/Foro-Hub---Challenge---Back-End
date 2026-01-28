package com.example.demo.usuario;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

/**
 * Entidad que representa a los usuarios en la base de datos y en el sistema de seguridad.
 * Implementa UserDetails para integrarse con el ecosistema de Spring Security.
 * @Table(name = "usuarios"): Mapea esta clase a la tabla física en MariaDB.
 */
@Table(name = "usuarios")
@Entity(name = "Usuario")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Usuario implements UserDetails {

    /**
     * @Id: Llave primaria.
     * @GeneratedValue: Incremento automático por parte de la base de datos.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String login;
    private String clave;

    /**
     * @Override: Define los permisos o roles del usuario.
     * En este caso, asignamos un rol fijo "ROLE_USER" a todos los usuarios.
     * @return Una colección de autoridades (roles).
     */
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_USER"));
    }

    /**
     * @Override: Indica a Spring Security cuál es el campo que contiene la contraseña.
     */
    @Override
    public String getPassword() {
        return clave;
    }

    /**
     * @Override: Indica a Spring Security cuál es el campo que identifica al usuario (username).
     */
    @Override
    public String getUsername() {
        return login;
    }

    // Nota: Los métodos accountsNonExpired, isAccountNonLocked, etc.,
    // se asumen como 'true' por defecto en implementaciones básicas de seguridad.
}