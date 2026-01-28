package com.example.demo;

import jakarta.annotation.PostConstruct;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.TimeZone;

/**
 * Clase principal (Entry Point) que inicia la aplicación Spring Boot.
 * @SpringBootApplication: Una anotación de conveniencia que combina:
 * - @Configuration: Permite registrar beans adicionales.
 * - @EnableAutoConfiguration: Indica a Spring que configure automáticamente las dependencias (como JPA o Security).
 * - @ComponentScan: Escanea todos los paquetes en busca de @Controllers, @Services y @Components.
 */
@SpringBootApplication
public class ForoHubChallengeBackEndApplication {

	/**
	 * Método main: Punto de entrada estándar de Java.
	 * SpringApplication.run: Inicia el servidor embebido (Tomcat) y carga el contexto de la aplicación.
	 */
	public static void main(String[] args) {
		SpringApplication.run(ForoHubChallengeBackEndApplication.class, args);
	}

	/**
	 * @PostConstruct: Indica que este método debe ejecutarse una sola vez
	 * inmediatamente después de que el contexto de la aplicación haya sido inicializado.
	 * * init(): Configura la zona horaria global de la aplicación.
	 * Al establecer "GMT-6", aseguras que las fechas de creación de los tópicos
	 * sean consistentes con tu horario local (México/Colima), evitando desfases en MariaDB.
	 */
	@PostConstruct
	public void init() {
		TimeZone.setDefault(TimeZone.getTimeZone("GMT-6"));
	}
}