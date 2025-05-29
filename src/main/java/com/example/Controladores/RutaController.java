package com.example.Controladores;

import com.example.Entidad.Calificacion;
import com.example.Entidad.Ruta;
import com.example.Repositorio.CalificacionRepository;
import com.example.Repositorio.ReservaRepository;
import com.example.Repositorio.RutaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.IOException;
import java.nio.file.*;
import java.util.List;

@Controller
public class RutaController {

    @Autowired
    private RutaRepository rutaRepository;

    @Autowired
    private ReservaRepository reservaRepository;

    @Autowired
    private CalificacionRepository calificacionRepository;


    private final String uploadDir = "src/main/resources/static/images/";

    // =====================================================
    // Sección ADMINISTRACIÓN DE RUTAS (Panel de Admin)
    // =====================================================

    // Mostrar panel de administración
    @GetMapping("/admin")
    public String verPanelAdmin(Model model) {
        List<Ruta> rutas = rutaRepository.findAll();
        model.addAttribute("rutas", rutas);
        return "admin"; // Vista: admin.html
    }

    // Eliminar una ruta (solo elimina la ruta sin gestionar las imágenes)
    @GetMapping("/admin/eliminar/{id}")
    public String eliminarRuta(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        Ruta ruta = rutaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Ruta no encontrada"));

        // Verificar si hay reservas asociadas a esta ruta
        if (!reservaRepository.findByRutaId(id).isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "No se puede eliminar la ruta porque tiene reservas asociadas.");
            return "redirect:/admin";
        }

        // Eliminar imagen
        String imagen = ruta.getImagen();
        if (imagen != null && !imagen.isEmpty()) {
            try {
                Path imagePath = Paths.get(uploadDir + imagen.replace("/images/", ""));
                Files.deleteIfExists(imagePath);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        // Eliminar calificaciones
        calificacionRepository.deleteByRutaId(id);

        // Eliminar la ruta
        rutaRepository.delete(ruta);

        redirectAttributes.addFlashAttribute("exito", "Ruta eliminada correctamente.");
        return "redirect:/admin";
    }


    // Mostrar formulario de edición de una ruta
    @GetMapping("/admin/editar/{id}")
    public String editarRuta(@PathVariable Long id, Model model) {
        Ruta ruta = rutaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Ruta no encontrada"));
        model.addAttribute("ruta", ruta);
        return "formulario_editar"; // Vista: formulario_editar.html
    }

    // Guardar ruta editada o nueva (maneja imagen principal)
    @PostMapping("/admin/guardar/{id}")
    public String guardarRuta(@PathVariable(required = false) Long id,
                              @ModelAttribute Ruta ruta,
                              @RequestParam("imagenFile") MultipartFile imagenFile,
                              Model model) {

        Ruta rutaFinal;

        if (id != null) {
            // Editar ruta existente
            rutaFinal = rutaRepository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Ruta no encontrada"));

            rutaFinal.setNombre(ruta.getNombre());
            rutaFinal.setDescripcion(ruta.getDescripcion());
            rutaFinal.setDuracion(ruta.getDuracion());
            rutaFinal.setDificultad(ruta.getDificultad());
            rutaFinal.setPrecio(ruta.getPrecio());

            if (!imagenFile.isEmpty()) {
                // Eliminar la imagen anterior si existe
                String imagenAnterior = rutaFinal.getImagen();
                if (imagenAnterior != null && !imagenAnterior.isEmpty()) {
                    try {
                        Path imagePath = Paths.get(uploadDir + imagenAnterior.replace("/images/", ""));
                        Files.deleteIfExists(imagePath); // Eliminar la imagen anterior
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }

                // Subir nueva imagen
                try {
                    String nombreArchivo = StringUtils.cleanPath(imagenFile.getOriginalFilename());
                    Path path = Paths.get(uploadDir + nombreArchivo);
                    Files.createDirectories(path.getParent());
                    Files.copy(imagenFile.getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);
                    rutaFinal.setImagen("/images/" + nombreArchivo);
                } catch (IOException e) {
                    e.printStackTrace();
                    model.addAttribute("error", "Error al actualizar la imagen principal.");
                    return "formulario_editar";
                }
            }

            rutaRepository.save(rutaFinal);

        } else {
            // Crear nueva ruta
            rutaFinal = ruta;

            if (!imagenFile.isEmpty()) {
                try {
                    String nombreArchivo = StringUtils.cleanPath(imagenFile.getOriginalFilename());
                    Path path = Paths.get(uploadDir + nombreArchivo);
                    Files.createDirectories(path.getParent());
                    Files.copy(imagenFile.getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);
                    rutaFinal.setImagen("/images/" + nombreArchivo);
                } catch (IOException e) {
                    e.printStackTrace();
                    model.addAttribute("error", "Error al guardar la imagen principal.");
                    return "admin/agregarRuta";
                }
            }

            rutaRepository.save(rutaFinal);
        }

        return "redirect:/admin";
    }

    // =====================================================
    // Sección VISTA PÚBLICA DE RUTAS
    // =====================================================

    // Mostrar las rutas en la página principal (index)
    @GetMapping("/")
    public String mostrarInicio(Model model) {
        List<Ruta> rutas = rutaRepository.findAll();
        model.addAttribute("rutas", rutas);
        return "index"; // Vista: index.html
    }

    // Mostrar los detalles de una ruta específica
    @GetMapping("/rutas/{id}")
    public String verRuta(@PathVariable Long id, Model model) {
        Ruta ruta = rutaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Ruta no encontrada"));
        model.addAttribute("ruta", ruta);

        return "Ruta";
    }
}
