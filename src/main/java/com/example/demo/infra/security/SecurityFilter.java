package com.example.demo.infra.security;

import com.example.demo.usuario.repository.UsuarioRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

/**
 * Filtro de seguridad que se ejecuta una vez por cada solicitud HTTP recibida.
 * @Component: Indica que es un componente genérico de Spring para que pueda ser inyectado.
 * OncePerRequestFilter: Clase base que garantiza una única ejecución por petición.
 */
@Component
public class SecurityFilter extends OncePerRequestFilter {

    @Autowired
    private TokenService tokenService;

    @Autowired
    private UsuarioRepository repository;

    /**
     * Método interno que realiza la lógica de filtrado y validación de tokens.
     * @Override: Indica que estamos sobrescribiendo el método de la clase base.
     * @param request Objeto que contiene la información de la petición HTTP.
     * @param response Objeto para manipular la respuesta HTTP.
     * @param filterChain Cadena de filtros que deben ejecutarse.
     */
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        // 1. Obtenemos el encabezado 'Authorization' de la petición.
        var authHeader = request.getHeader("Authorization");

        // 2. Si el encabezado está presente, procesamos el token.
        if (authHeader != null) {
            // Limpiamos el prefijo 'Bearer ' para obtener solo la cadena del token JWT.
            var token = authHeader.replace("Bearer ", "");

            // Usamos TokenService para validar el token y extraer el nombre de usuario (Subject).
            var nombreUsuario = tokenService.getSubject(token);

            if (nombreUsuario != null) {
                // Token válido: Buscamos al usuario en la base de datos MariaDB.
                var usuario = repository.findByLogin(nombreUsuario);

                // Creamos un objeto de autenticación manual para indicarle a Spring que el usuario es válido.
                var authentication = new UsernamePasswordAuthenticationToken(usuario, null, usuario.getAuthorities());

                // Forzamos el inicio de sesión en el contexto de seguridad para esta petición específica.
                SecurityContextHolder.getContext().setAuthentication(authentication);
            }
        }

        // 3. Importante: Pasamos la petición al siguiente filtro en la cadena.
        // Si no se llama a este método, la petición se detiene y no llegará al controlador.
        filterChain.doFilter(request, response);
    }
}