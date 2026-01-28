package com.example.demo.controller;

import com.example.demo.topic.topico.model.topic.DatosActualizacionTopico;
import com.example.demo.topic.topico.model.topic.DatosDetalleTopico;
import com.example.demo.topic.topico.model.topic.DatosListadoTopico;
import com.example.demo.topic.topico.Topico;
import com.example.demo.topic.topico.model.topic.DatosRegistroTopico;
import com.example.demo.topic.topico.repository.TopicoRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

/**
 * Controlador REST para la gestión de tópicos del foro.
 * @RestController: Combina @Controller y @ResponseBody.
 * @RequestMapping("/topicos"): Define la ruta base para todos los endpoints de este controlador.
 */
@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    private TopicoRepository repository;

    /**
     * Registra un nuevo tópico en la base de datos.
     * @Transactional: Asegura que la operación sea atómica (commit o rollback).
     * @Valid: Dispara la validación de Bean Validation definida en el DTO.
     */
    @PostMapping
    @Transactional
    public ResponseEntity registrar(@RequestBody @Valid DatosRegistroTopico datos) {
        // Regla de negocio: Evitar tópicos con el mismo título y mensaje (Duplicados)
        if (repository.existsByTituloAndMensaje(datos.titulo(), datos.mensaje())) {
            return ResponseEntity.badRequest().body("Ya existe un tópico con este título y mensaje.");
        }

        // Se mapea el DTO a la Entidad JPA para persistencia
        Topico topico = new Topico(datos);
        repository.save(topico);

        return ResponseEntity.ok("Tópico registrado con éxito.");
    }

    /**
     * Lista tópicos de forma paginada.
     * @PageableDefault: Configura valores por defecto para tamaño, orden y dirección de la lista.
     */
    @GetMapping
    public ResponseEntity<Page<DatosListadoTopico>> listar(
            @PageableDefault(size = 10, sort = "fechaCreacion", direction = Sort.Direction.ASC) Pageable paginacion) {

        // Se transforman las entidades a DTOs de listado para no exponer la entidad completa
        var pagina = repository.findAll(paginacion).map(DatosListadoTopico::new);

        return ResponseEntity.ok(pagina);
    }

    /**
     * Busca tópicos filtrando por nombre de curso y año de creación.
     */
    @GetMapping("/buscar")
    public ResponseEntity<Page<DatosListadoTopico>> buscar(
            @RequestParam String curso,
            @RequestParam int anio,
            @PageableDefault(size = 10) Pageable paginacion) {

        var pagina = repository.findByCursoAndFechaCreacionYear(curso, anio, paginacion)
                .map(DatosListadoTopico::new);
        return ResponseEntity.ok(pagina);
    }

    /**
     * Obtiene los detalles de un tópico específico por su ID.
     * @PathVariable: Vincula el segmento {id} de la URL al parámetro del método.
     */
    @GetMapping("/{id}")
    public ResponseEntity detallar(@PathVariable Long id) {
        return repository.findById(id)
                .map(topico -> ResponseEntity.ok(new DatosDetalleTopico(topico)))
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Actualiza los datos de un tópico existente.
     * Incluye validación de existencia y manejo de errores con try-catch.
     */
    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity actualizar(@PathVariable Long id, @RequestBody @Valid DatosActualizacionTopico datos) {
        try {
            // 1. Verificación de existencia del recurso
            Optional<Topico> topicoOptional = repository.findById(id);

            if (topicoOptional.isPresent()) {
                Topico topico = topicoOptional.get();

                // 2. Regla de negocio: Verificar que el nuevo título/mensaje no cause duplicidad con OTRO registro
                boolean existeDuplicado = repository.existsByTituloAndMensaje(datos.titulo(), datos.mensaje());

                if (existeDuplicado && (!topico.getTitulo().equals(datos.titulo()) || !topico.getMensaje().equals(datos.mensaje()))) {
                    return ResponseEntity.badRequest().body("Error: Ya existe otro tópico con el mismo título y mensaje.");
                }

                // 3. Actualización delegada a la entidad (Dirty Checking de Hibernate hará el update)
                topico.actualizarDatos(datos);

                return ResponseEntity.ok(new DatosDetalleTopico(topico));
            }

            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("El tópico con ID " + id + " no existe.");

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error al actualizar el tópico: " + e.getMessage());
        }
    }

    /**
     * Elimina físicamente un tópico por su ID.
     * Retorna 204 No Content si la operación es exitosa.
     */
    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity eliminar(@PathVariable Long id) {
        try {
            Optional<Topico> topicoOptional = repository.findById(id);

            if (topicoOptional.isPresent()) {
                repository.deleteById(id);
                return ResponseEntity.noContent().build();
            }

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("El tópico con ID " + id + " no existe.");

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error al intentar eliminar: " + e.getMessage());
        }
    }
}