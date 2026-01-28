package com.example.demo.controller;

import com.example.demo.infra.security.DatosJWTToken;
import com.example.demo.infra.security.TokenService;
import com.example.demo.usuario.Usuario;
import com.example.demo.usuario.model.DatosAutenticacionUsuario;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controlador para manejar los procesos de autenticación de la API.
 * * @RestController: Define esta clase como un controlador de tipo REST.
 * @RequestMapping("/login"): Mapea todas las solicitudes que lleguen a la ruta /login.
 */
@RestController
@RequestMapping("/login")
public class AutenticacionController {

    /**
     * AuthenticationManager: Clase de Spring Security encargada de procesar
     * una solicitud de autenticación.
     */
    @Autowired
    private AuthenticationManager manager;

    /**
     * TokenService: Servicio personalizado para la generación y validación de tokens JWT.
     */
    @Autowired
    private TokenService tokenService;

    /**
     * Endpoint para autenticar a los usuarios.
     * * @PostMapping: Indica que este método responde a solicitudes HTTP POST.
     * @RequestBody: Indica que los datos de entrada vienen en el cuerpo de la solicitud JSON.
     * @Valid: Activa la validación de los campos del DTO (como @NotBlank).
     * * @param datos Contiene el login y la clave enviados por el usuario.
     * @return ResponseEntity con el token JWT si la autenticación es exitosa.
     */
    @PostMapping
    public ResponseEntity autenticarUsuario(@RequestBody @Valid DatosAutenticacionUsuario datos) {

        // 1. Creamos un token de autenticación con los datos recibidos (login y password).
        // Este objeto es el estándar que usa Spring Security para representar credenciales.
        var authenticationToken = new UsernamePasswordAuthenticationToken(datos.login(), datos.clave());

        // 2. El AuthenticationManager valida las credenciales.
        // Internamente llama a nuestro servicio 'AutenticacionService' para buscar en la base de datos.
        var usuarioAutenticado = manager.authenticate(authenticationToken);

        // 3. Si la autenticación es válida, obtenemos el objeto principal (nuestro modelo Usuario).
        // El 'Principal' contiene toda la información del usuario que acaba de loguearse.
        var usuario = (Usuario) usuarioAutenticado.getPrincipal();

        // 4. Generamos el token JWT físico utilizando nuestro TokenService.
        var JWTtoken = tokenService.generarToken(usuario);

        // 5. Devolvemos el token envuelto en un DTO (DatosJWTToken) con un estado HTTP 200 OK.
        return ResponseEntity.ok(new DatosJWTToken(JWTtoken));
    }
}