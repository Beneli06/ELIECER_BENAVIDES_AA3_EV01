package co.sena.ga7.app.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Controlador para la página de inicio.
 */
@Controller
public class HomeController {

    /**
     * Maneja las solicitudes a la raíz del sitio y a /index.
     * @return El nombre de la vista de la página de inicio (index).
     */
    @GetMapping({"/", "/index"})
    public String index() {
        return "index";
    }
}
