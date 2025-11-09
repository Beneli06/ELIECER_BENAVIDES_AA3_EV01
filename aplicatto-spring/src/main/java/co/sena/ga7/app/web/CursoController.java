package co.sena.ga7.app.web;

import co.sena.ga7.app.domain.Curso;
import co.sena.ga7.app.repository.UsuarioRepository;
import co.sena.ga7.app.service.CursoService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador para la gestión de cursos.
 * Maneja las solicitudes web relacionadas con los cursos.
 */
@Controller
@RequestMapping("/cursos")
public class CursoController {

    private final CursoService cursoService;
    private final UsuarioRepository usuarioRepository;

    /**
     * Constructor para inyectar las dependencias del servicio y repositorio.
     * @param c Servicio de cursos.
     * @param u Repositorio de usuarios.
     */
    public CursoController(CursoService c, UsuarioRepository u) {
        this.cursoService = c;
        this.usuarioRepository = u;
    }

    /**
     * Muestra la lista de todos los cursos.
     * @param model El modelo para pasar datos a la vista.
     * @return El nombre de la vista de la lista de cursos.
     */
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("cursos", cursoService.listar());
        return "cursos/list";
    }

    /**
     * Muestra el formulario para crear un nuevo curso.
     * @param model El modelo para pasar datos a la vista.
     * @return El nombre de la vista del formulario de curso.
     */
    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("curso", new Curso());
        model.addAttribute("docentes", usuarioRepository.findAll());
        return "cursos/form";
    }

    /**
     * Procesa la creación de un nuevo curso.
     * @param curso El curso a crear, validado.
     * @param br El resultado del binding para verificar errores de validación.
     * @param model El modelo para pasar datos a la vista.
     * @return Redirige a la lista de cursos si es exitoso, de lo contrario, vuelve al formulario.
     */
    @PostMapping
    public String crear(@Valid @ModelAttribute("curso") Curso curso, BindingResult br, Model model) {
        if (br.hasErrors()) {
            model.addAttribute("docentes", usuarioRepository.findAll());
            return "cursos/form";
        }
        cursoService.crear(curso);
        return "redirect:/cursos";
    }

    /**
     * Elimina un curso por su ID.
     * @param id El ID del curso a eliminar.
     * @return Redirige a la lista de cursos.
     */
    @GetMapping("/{id}/eliminar")
    public String eliminar(@PathVariable Long id) {
        cursoService.eliminar(id);
        return "redirect:/cursos";
    }
}
