package com.example.demo.infra.security;

/**
 * Record (DTO - Data Transfer Object) para encapsular la respuesta del Token JWT.
 * * Un 'record' en Java es una clase inmutable que genera automáticamente
 * los métodos getter, constructor, equals, hashCode y toString.
 * * @param jwTtoken El string del token generado que será enviado al cliente.
 */
public record DatosJWTToken(String jwTtoken) {
    /**
     * En este caso, el cuerpo del record está vacío porque Spring Boot se encarga
     * de serializar este objeto a un formato JSON automáticamente cuando se
     * retorna en el ResponseEntity del controlador.
     * * Resultado esperado en el cliente (JSON):
     * {
     * "jwTtoken": "eyJhbGciOiJIUzI1NiIsInR5c..."
     * }
     */
}