package com.example.demo.topic.topico;

import com.example.demo.topic.topico.model.topic.DatosActualizacionTopico;
import com.example.demo.topic.topico.model.topic.DatosRegistroTopico;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Entidad JPA que representa la tabla 'topicos' en la base de datos.
 * @Table(name = "topicos"): Especifica el nombre real de la tabla en MariaDB.
 * @Entity(name = "Topico"): Declara que esta clase es una entidad persistente.
 */
@Table(name = "topicos")
@Entity(name = "Topico")
/**
 * Anotaciones de Lombok para reducir código repetitivo (Boilerplate):
 * @Getter: Genera automáticamente los métodos get para todos los campos.
 * @NoArgsConstructor: Genera el constructor vacío (obligatorio para JPA).
 * @AllArgsConstructor: Genera un constructor con todos los atributos.
 * @EqualsAndHashCode(of = "id"): Usa solo el ID para comparar si dos objetos son iguales.
 */
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Topico {

    /**
     * @Id: Define la llave primaria de la tabla.
     * @GeneratedValue: Indica que el ID es autoincremental (IDENTITY) manejado por la DB.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String mensaje;
    private String autor;
    private String curso;

    // Campo que registra el momento exacto de la creación
    private LocalDateTime fechaCreacion;

    // Estado del tópico (ej: ABIERTO, CERRADO, SOLUCIONADO)
    private String status;

    /**
     * Constructor personalizado para crear un Topico a partir de un DTO de registro.
     * Útil para mapear los datos que vienen de la API hacia la base de datos.
     * @param datos DTO con la información enviada por el usuario.
     */
    public Topico(DatosRegistroTopico datos) {
        this.titulo = datos.titulo();
        this.mensaje = datos.mensaje();
        this.autor = datos.autor();
        this.curso = datos.curso();
        this.fechaCreacion = LocalDateTime.now(); // Fecha automática al registrar
        this.status = "ABIERTO"; // Estado inicial por defecto
    }

    /**
     * Método para actualizar la información de la entidad basándose en un DTO.
     * Gracias a @Transactional en el controlador, cualquier cambio aquí se refleja
     * automáticamente en la base de datos (Dirty Checking).
     * @param datos DTO con la información actualizada.
     */
    public void actualizarDatos(DatosActualizacionTopico datos) {
        this.titulo = datos.titulo();
        this.mensaje = datos.mensaje();
        this.autor = datos.autor();
        this.curso = datos.curso();
    }
}