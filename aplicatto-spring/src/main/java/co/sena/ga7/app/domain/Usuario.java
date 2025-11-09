package co.sena.ga7.app.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

/**
 * Representa un usuario en el sistema.
 * Esta entidad se mapea a la tabla "usuarios" en la base de datos.
 */
@Entity
@Table(name = "usuarios")
public class Usuario {

    /**
     * Identificador único del usuario.
     * Se genera automáticamente por la base de datos.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Nombre completo del usuario.
     * No puede ser nulo o vacío.
     */
    @NotBlank
    @Column(nullable = false, length = 120)
    private String nombre;

    /**
     * Correo electrónico del usuario.
     * Debe ser un formato de email válido, no nulo y único.
     */
    @Email
    @NotBlank
    @Column(nullable = false, unique = true, length = 120)
    private String email;

    /**
     * Rol asignado al usuario.
     * La relación es muchos a uno (varios usuarios pueden tener el mismo rol).
     */
    @ManyToOne(optional = false)
    @JoinColumn(name = "rol_id")
    private Rol rol;

    /**
     * Constructor por defecto.
     */
    public Usuario() {
    }

    /**
     * Constructor para crear un usuario con nombre, email y rol.
     * @param nombre El nombre del usuario.
     * @param email El email del usuario.
     * @param rol El rol del usuario.
     */
    public Usuario(String nombre, String email, Rol rol) {
        this.nombre = nombre;
        this.email = email;
        this.rol = rol;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Rol getRol() {
        return rol;
    }

    public void setRol(Rol rol) {
        this.rol = rol;
    }
}
