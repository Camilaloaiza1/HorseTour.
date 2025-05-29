package com.example.Controladores;

import com.example.Entidad.Calificacion;
import com.example.Entidad.Ruta;
import com.example.Repositorio.CalificacionRepository;
import com.example.Repositorio.RutaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Controller
public class VistaController {

    @Autowired
    private RutaRepository rutaRepository;

    @Autowired
    private CalificacionRepository calificacionRepository;

    // Página principal con listado de rutas
    @GetMapping("/index")
    public String comienzo(Model model) {
        model.addAttribute("rutas", rutaRepository.findAll());
        return "index";
    }

    // Página de administración de rutas
    @GetMapping("/Crud")
    public String Crud_Admin() {
        return "Crud";
    }

    // Página de inicio de sesión
    @GetMapping("/Login")
    public String Login() {
        return "Login";
    }

    // Página de vista de una ruta (general)
    @GetMapping("/Ruta")
    public String Ruta() {
        return "Ruta";
    }

    // Formulario para agregar una nueva ruta
    @GetMapping("/agregarRuta")
    public String mostrarFormularioAgregarRuta(Model model) {
        model.addAttribute("ruta", new Ruta());
        return "agregarRuta";
    }

    // Página de detalle de una ruta específica
    @GetMapping("/ruta/{id}")
    public String verRuta(@PathVariable Long id, Model model) {
        Ruta ruta = rutaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ruta no encontrada"));
        List<Calificacion> calificaciones = calificacionRepository.findByRutaId(id);

        double promedio = 0.0;
        if (!calificaciones.isEmpty()) {
            promedio = calificaciones.stream()
                    .mapToInt(Calificacion::getPuntuacion)
                    .average()
                    .orElse(0.0);
        }

        model.addAttribute("ruta", ruta);
        model.addAttribute("calificaciones", calificaciones);
        model.addAttribute("promedioCalificacion", promedio);

        return "Ruta"; // Vista: Ruta.html
    }
}
