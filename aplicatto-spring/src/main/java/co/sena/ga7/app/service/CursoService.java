package co.sena.ga7.app.service;

import co.sena.ga7.app.domain.Curso;
import co.sena.ga7.app.domain.Rol;
import co.sena.ga7.app.domain.Usuario;
import co.sena.ga7.app.repository.CursoRepository;
import co.sena.ga7.app.repository.RolRepository;
import co.sena.ga7.app.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Servicio para la gestión de cursos.
 * Proporciona la lógica de negocio para operaciones CRUD y otras relacionadas con los cursos.
 */
@Service
@Transactional
public class CursoService {

    private final CursoRepository cursoRepo;
    private final UsuarioRepository usuarioRepo;
    private final RolRepository rolRepo;

    /**
     * Constructor para inyectar las dependencias de los repositorios.
     * @param c Repositorio de cursos.
     * @param u Repositorio de usuarios.
     * @param r Repositorio de roles.
     */
    public CursoService(CursoRepository c, UsuarioRepository u, RolRepository r) {
        this.cursoRepo = c;
        this.usuarioRepo = u;
        this.rolRepo = r;
    }

    /**
     * Obtiene una lista de todos los cursos.
     * @return Una lista de entidades {@link Curso}.
     */
    @Transactional(readOnly = true)
    public List<Curso> listar() {
        return cursoRepo.findAll();
    }

    /**
     * Crea un nuevo curso en la base de datos.
     * Valida que el usuario asignado como docente tenga el rol "DOCENTE".
     * @param c El curso a crear.
     * @return El curso guardado con su ID asignado.
     * @throws IllegalArgumentException si el usuario no tiene el rol de "DOCENTE".
     */
    public Curso crear(Curso c) {
        Usuario docente = usuarioRepo.findById(c.getDocente().getId()).orElseThrow();
        Rol rolDocente = rolRepo.findByNombre("DOCENTE").orElseThrow();
        if (!docente.getRol().getId().equals(rolDocente.getId())) {
            throw new IllegalArgumentException("El usuario no tiene rol DOCENTE");
        }
        c.setDocente(docente);
        return cursoRepo.save(c);
    }

    /**
     * Elimina un curso por su ID.
     * @param id El ID del curso a eliminar.
     */
    public void eliminar(Long id) {
        cursoRepo.deleteById(id);
    }
}
