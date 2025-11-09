package co.sena.ga7.app.service;

import co.sena.ga7.app.domain.Rol;
import co.sena.ga7.app.domain.Usuario;
import co.sena.ga7.app.repository.RolRepository;
import co.sena.ga7.app.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

/**
 * Servicio para la gestión de usuarios.
 * Proporciona la lógica de negocio para operaciones CRUD y otras relacionadas con los usuarios.
 */
@Service
@Transactional
public class UsuarioService {

    private final UsuarioRepository usuarioRepo;
    private final RolRepository rolRepo;

    /**
     * Constructor para inyectar las dependencias de los repositorios.
     * @param usuarioRepo Repositorio de usuarios.
     * @param rolRepo Repositorio de roles.
     */
    public UsuarioService(UsuarioRepository usuarioRepo, RolRepository rolRepo) {
        this.usuarioRepo = usuarioRepo;
        this.rolRepo = rolRepo;
    }

    /**
     * Obtiene una lista de todos los usuarios.
     * @return Una lista de entidades {@link Usuario}.
     */
    @Transactional(readOnly = true)
    public List<Usuario> listar() {
        return usuarioRepo.findAll();
    }

    /**
     * Crea un nuevo usuario en la base de datos.
     * Valida que el rol asignado al usuario sea válido.
     * @param u El usuario a crear.
     * @return El usuario guardado con su ID asignado.
     * @throws IllegalArgumentException si no se selecciona un rol válido.
     */
    public Usuario crear(Usuario u) {
        if (u.getRol() == null || u.getRol().getId() == null) {
            throw new IllegalArgumentException("Seleccione un rol válido");
        }
        Rol rol = rolRepo.findById(u.getRol().getId()).orElseThrow(() -> new IllegalArgumentException("El rol especificado no existe"));
        u.setRol(rol);
        return usuarioRepo.save(u);
    }

    /**
     * Elimina un usuario por su ID.
     * @param id El ID del usuario a eliminar.
     */
    public void eliminar(Long id) {
        Objects.requireNonNull(id, "El ID de usuario no puede ser nulo");
        usuarioRepo.deleteById(id);
    }
}
