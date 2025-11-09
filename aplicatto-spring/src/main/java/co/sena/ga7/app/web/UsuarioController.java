package co.sena.ga7.app.web;
import co.sena.ga7.app.domain.Usuario; import co.sena.ga7.app.repository.RolRepository; import co.sena.ga7.app.service.UsuarioService;
import jakarta.validation.Valid; import org.springframework.stereotype.Controller; import org.springframework.ui.Model; import org.springframework.validation.BindingResult; import org.springframework.web.bind.annotation.*;
@Controller @RequestMapping("/usuarios")
public class UsuarioController {
  private final UsuarioService usuarioService; private final RolRepository rolRepository;
  public UsuarioController(UsuarioService u, RolRepository r){ this.usuarioService=u; this.rolRepository=r; }
  @GetMapping public String listar(Model model){ model.addAttribute("usuarios", usuarioService.listar()); return "usuarios/list"; }
  @GetMapping("/nuevo") public String nuevo(Model model){ model.addAttribute("usuario", new Usuario()); model.addAttribute("roles", rolRepository.findAll()); return "usuarios/form"; }
  @PostMapping public String crear(@Valid @ModelAttribute("usuario") Usuario usuario, BindingResult br, Model model){
    if(br.hasErrors()){ model.addAttribute("roles", rolRepository.findAll()); return "usuarios/form"; }
    usuarioService.crear(usuario); return "redirect:/usuarios"; }
  @GetMapping("/{id}/eliminar") public String eliminar(@PathVariable Long id){ usuarioService.eliminar(id); return "redirect:/usuarios"; }
}
