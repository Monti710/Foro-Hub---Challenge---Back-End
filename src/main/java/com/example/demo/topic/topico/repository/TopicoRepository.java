package com.example.demo.topic.topico.repository;

import com.example.demo.topic.topico.Topico;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Interfaz de repositorio para la entidad Topico.
 * @Repository: Indica que esta interfaz es un componente de acceso a datos.
 * JpaRepository<Topico, Long>: Proporciona métodos CRUD básicos (save, findById, delete, etc.)
 * vinculados a la entidad Topico y su ID de tipo Long.
 */
@Repository
public interface TopicoRepository extends JpaRepository<Topico, Long> {

    /**
     * Query Method: Verifica si existe un registro con el mismo título y mensaje.
     * Spring genera automáticamente el SQL: SELECT count(*) > 0 FROM topicos WHERE titulo = ? AND mensaje = ?
     * * @param titulo El título del tópico a buscar.
     * @param mensaje El contenido del mensaje a buscar.
     * @return true si ya existe un duplicado, false en caso contrario.
     */
    boolean existsByTituloAndMensaje(String titulo, String mensaje);

    /**
     * Query Method con Paginación: Busca tópicos filtrados por curso y año.
     * Spring interpreta el nombre del método para generar la consulta con filtros y paginación.
     * * @param curso Nombre del curso asociado al tópico.
     * @param year Año de creación (extraído de la fecha de creación).
     * @param paginacion Objeto que contiene la información de página, tamaño y orden.
     * @return Una página (Page) de resultados de tipo Topico.
     */
    Page<Topico> findByCursoAndFechaCreacionYear(String curso, int year, Pageable paginacion);
}