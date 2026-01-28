package com.example.demo.usuario.repository;

import com.example.demo.usuario.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Repository;

/**
 * Interfaz de repositorio para la entidad Usuario.
 * @Repository: Indica que esta interfaz es un componente de acceso a datos de Spring.
 * JpaRepository<Usuario, Long>: Hereda todos los métodos CRUD (crear, leer, actualizar, borrar)
 * para la entidad Usuario, utilizando un ID de tipo Long.
 */
@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    /**
     * Query Method: Busca un usuario en la base de datos MariaDB por su campo 'login'.
     * Este método es esencial para el proceso de autenticación.
     * * @param login El nombre de usuario ingresado en el proceso de login.
     * @return Un objeto que implementa UserDetails (nuestra entidad Usuario),
     * permitiendo que Spring Security valide la sesión.
     */
    UserDetails findByLogin(String login);
}