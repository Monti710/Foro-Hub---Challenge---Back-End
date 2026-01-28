package com.example.demo.infra.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

/**
 * Clase de configuración para la seguridad de la aplicación.
 * @Configuration: Indica a Spring que esta es una clase de configuración de Beans.
 * @EnableWebSecurity: Habilita el soporte de seguridad web de Spring Security.
 */
@Configuration
@EnableWebSecurity
public class SecurityConfigurations {

    /**
     * @Autowired: Inyectamos nuestro filtro personalizado que validará el token JWT.
     */
    @Autowired
    private SecurityFilter securityFilter;

    /**
     * Define la cadena de filtros de seguridad.
     * @Bean: Registra el retorno de este método como un Bean gestionado por Spring.
     * @param http Objeto que permite configurar la seguridad basada en peticiones HTTP.
     * @return SecurityFilterChain configurado.
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http.csrf(csrf -> csrf.disable()) // Deshabilitamos CSRF porque usaremos tokens (Stateless)
                .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS)) // La API no guardará sesiones en el servidor
                .authorizeHttpRequests(req -> {
                    // Permitimos acceso público al endpoint de login mediante POST
                    req.requestMatchers(HttpMethod.POST, "/login").permitAll();
                    // Cualquier otra solicitud requiere que el usuario esté autenticado
                    req.anyRequest().authenticated();
                })
                // Agregamos nuestro filtro de validación de tokens ANTES del filtro de autenticación estándar de Spring
                .addFilterBefore(securityFilter, UsernamePasswordAuthenticationFilter.class)
                .build();
    }

    /**
     * Configura el AuthenticationManager, que es el objeto central que coordina la autenticación.
     * @Override: Aunque no tiene la etiqueta explícita, estamos exponiendo la configuración
     * estándar de Spring como un Bean para poder inyectarlo en el controlador.
     */
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
        return configuration.getAuthenticationManager();
    }

    /**
     * Define el algoritmo de encriptación de contraseñas.
     * @return BCryptPasswordEncoder: Utiliza el algoritmo hashing BCrypt, estándar de la industria.
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}