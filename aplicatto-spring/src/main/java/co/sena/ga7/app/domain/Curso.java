package co.sena.ga7.app.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

/**
 * Representa un curso en el sistema.
 * Esta entidad se mapea a la tabla "cursos" en la base de datos.
 */
@Entity
@Table(name = "cursos")
public class Curso {

    /**
     * Identificador único del curso.
     * Se genera automáticamente por la base de datos.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Nombre del curso.
     * No puede ser nulo o vacío.
     */
    @NotBlank
    @Column(nullable = false, length = 150)
    private String nombre;

    /**
     * Descripción detallada del curso.
     */
    @Column(columnDefinition = "TEXT")
    private String descripcion;

    /**
     * El usuario (docente) que imparte el curso.
     * La relación es muchos a uno (varios cursos pueden ser impartidos por el mismo docente).
     */
    @ManyToOne(optional = false)
    @JoinColumn(name = "docente_id")
    private Usuario docente;

    /**
     * Constructor por defecto.
     */
    public Curso() {
    }

    /**
     * Constructor para crear un curso con nombre, descripción y docente.
     * @param nombre El nombre del curso.
     * @param descripcion La descripción del curso.
     * @param docente El docente que imparte el curso.
     */
    public Curso(String nombre, String descripcion, Usuario docente) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.docente = docente;
    }

    // Getters y Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Usuario getDocente() {
        return docente;
    }

    public void setDocente(Usuario docente) {
        this.docente = docente;
    }
}
