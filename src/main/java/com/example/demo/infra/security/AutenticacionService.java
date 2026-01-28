package com.example.demo.infra.security;

import com.example.demo.usuario.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/**
 * Servicio encargado de la lógica de autenticación de Spring Security.
 */
@Service
public class AutenticacionService implements UserDetailsService {

    /**
     * @Autowired: Inyección de dependencias.
     * Le indica a Spring que él debe buscar una instancia de 'UsuarioRepository'
     * y "conectarla" automáticamente aquí para que podamos usarla sin hacer un 'new'.
     */
    @Autowired
    private UsuarioRepository repository;

    /**
     * @Override: Anotación de Java que indica que este método está
     * sobrescribiendo un comportamiento definido en la interfaz (UserDetailsService).
     * Asegura que el nombre y la firma del método sean exactamente los que la seguridad requiere.
     */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Buscamos el usuario en MariaDB a través del login proporcionado.
        return repository.findByLogin(username);
    }
}