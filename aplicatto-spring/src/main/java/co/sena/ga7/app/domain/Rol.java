package co.sena.ga7.app.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

/**
 * Representa un rol en el sistema (ej. Administrador, Docente, Estudiante).
 * Esta entidad se mapea a la tabla "roles" en la base de datos.
 */
@Entity
@Table(name = "roles")
public class Rol {

    /**
     * Identificador único del rol.
     * Se genera automáticamente por la base de datos.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Nombre del rol.
     * No puede ser nulo, vacío y debe ser único.
     */
    @NotBlank
    @Column(nullable = false, unique = true, length = 40)
    private String nombre;

    /**
     * Constructor por defecto.
     */
    public Rol() {
    }

    /**
     * Constructor para crear un rol con un nombre específico.
     * @param nombre El nombre del rol.
     */
    public Rol(String nombre) {
        this.nombre = nombre;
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
}
