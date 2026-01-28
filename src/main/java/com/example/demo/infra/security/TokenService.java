package com.example.demo.infra.security;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.example.demo.usuario.Usuario;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

/**
 * Servicio encargado de la generación y validación de tokens JWT (JSON Web Token).
 * @Service: Indica que esta clase es un componente de servicio de Spring.
 */
@Service
public class TokenService {

    /**
     * @Value: Inyecta el valor de la propiedad definida en application.properties.
     * Esta clave secreta es fundamental para firmar los tokens y asegurar que no sean falsificados.
     */
    @Value("${api.security.secret}")
    private String apiSecret;

    /**
     * Genera un token JWT para un usuario autenticado.
     * @param usuario La entidad del usuario que ha iniciado sesión.
     * @return Un string que representa el token JWT firmado.
     */
    public String generarToken(Usuario usuario) {
        try {
            // Definimos el algoritmo de firma (HMAC256) usando la clave secreta.
            Algorithm algoritmo = Algorithm.HMAC256(apiSecret);

            return JWT.create()
                    .withIssuer("ForoHub")             // Identifica quién emite el token.
                    .withSubject(usuario.getLogin())    // Define el dueño del token (nombre de usuario).
                    .withClaim("id", usuario.getId())  // Agrega información adicional (ID del usuario).
                    .withExpiresAt(generarFechaExpiracion()) // Establece el tiempo de validez.
                    .sign(algoritmo);                  // Firma el token con el algoritmo.
        } catch (JWTCreationException exception){
            throw new RuntimeException("Error al generar el token JWT", exception);
        }
    }

    /**
     * Valida el token y extrae el 'Subject' (nombre de usuario) contenido en él.
     * @param token El token recibido desde el cliente.
     * @return El login del usuario si el token es válido.
     * @throws RuntimeException si el token es inválido o ha expirado.
     */
    public String getSubject(String token) {
        if (token == null) {
            throw new RuntimeException("Token nulo");
        }
        try {
            Algorithm algoritmo = Algorithm.HMAC256(apiSecret);
            return JWT.require(algoritmo)
                    .withIssuer("ForoHub") // Valida que el emisor sea el correcto.
                    .build()
                    .verify(token)          // Verifica la firma y la fecha de expiración.
                    .getSubject();         // Extrae el nombre de usuario.
        } catch (JWTVerificationException exception) {
            throw new RuntimeException("Token JWT inválido o expirado");
        }
    }

    /**
     * Calcula la fecha de expiración del token.
     * @return Un objeto Instant que representa el momento de expiración.
     */
    private Instant generarFechaExpiracion() {
        // Establecemos que el token caduque en 2 horas.
        // Se utiliza ZoneOffset para ajustar a la zona horaria local (ej: -06:00 para México).
        return LocalDateTime.now().plusHours(2).toInstant(ZoneOffset.of("-06:00"));
    }
}