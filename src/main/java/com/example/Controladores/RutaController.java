package com.example.Controladores;

import com.example.Entidad.ImagenRuta;
import com.example.Entidad.Ruta;
import com.example.Repositorio.ImagenRutaRepository;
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
    private ImagenRutaRepository imagenRutaRepository;

    private final String uploadDir = "src/main/resources/static/images/";

    // Panel de administración de rutas (CRUD)
    @GetMapping("/admin")
    public String verPanelAdmin(Model model) {
        List<Ruta> rutas = rutaRepository.findAll();
        System.out.println("Rutas encontradas en la BD: " + rutas.size());
        model.addAttribute("rutas", rutas);
        return "Crud";
    }

    @GetMapping("/admin/eliminar/{id}")
    public String eliminarRuta(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        Ruta ruta = rutaRepository.findById(id).orElse(null);

        if (ruta == null) {
            redirectAttributes.addFlashAttribute("error", "Ruta no encontrada.");
        } else if (!reservaRepository.findByRutaId(id).isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "No se puede eliminar una ruta con reservas activas.");
        } else {
            // Eliminar imágenes asociadas en disco y en la base de datos
            List<ImagenRuta> imagenes = imagenRutaRepository.findByRutaId(id);
            for (ImagenRuta imagen : imagenes) {
                try {
                    Path path = Paths.get(uploadDir + imagen.getNombreArchivo());
                    Files.deleteIfExists(path);
                } catch (IOException e) {
                    // Puedes loguear el error si quieres
                }
                imagenRutaRepository.delete(imagen);
            }
            rutaRepository.delete(ruta);
            redirectAttributes.addFlashAttribute("success", "Ruta eliminada exitosamente.");
        }
        return "redirect:/admin";
    }

    @GetMapping("/admin/editar/{id}")
    public String mostrarEditarRuta(@PathVariable Long id, Model model) {
        Ruta ruta = rutaRepository.findById(id).orElse(null);
        if (ruta == null) return "redirect:/admin";
        model.addAttribute("ruta", ruta);
        return "editarRuta";
    }

    @GetMapping("/admin/nueva")
    public String nuevaRuta(Model model) {
        model.addAttribute("ruta", new Ruta());
        return "agregarRuta";
    }

    @PostMapping("/admin/guardar")
    public String guardarRuta(@ModelAttribute("ruta") Ruta ruta,
                              @RequestParam("file") MultipartFile file,
                              RedirectAttributes redirectAttributes) {
        try {
            if (!file.isEmpty()) {
                String filename = StringUtils.cleanPath(file.getOriginalFilename());
                Path path = Paths.get(uploadDir + filename);
                Files.copy(file.getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);
                ruta.setImagen("/images/" + filename);
            } else if (ruta.getId() != null) {
                Ruta existente = rutaRepository.findById(ruta.getId()).orElse(null);
                if (existente != null) ruta.setImagen(existente.getImagen());
            }
            rutaRepository.save(ruta);
            redirectAttributes.addFlashAttribute("success", "Ruta guardada exitosamente.");
        } catch (IOException e) {
            redirectAttributes.addFlashAttribute("error", "Error al guardar la imagen.");
        }
        return "redirect:/admin";
    }

    // Subir imágenes adicionales a una ruta
    @PostMapping("/admin/{id}/agregar-imagen")
    public String agregarImagenRuta(@PathVariable Long id,
                                    @RequestParam("imagenRuta") MultipartFile file,
                                    RedirectAttributes redirectAttributes) {
        Ruta ruta = rutaRepository.findById(id).orElse(null);
        if (ruta == null) {
            redirectAttributes.addFlashAttribute("error", "Ruta no encontrada.");
            return "redirect:/admin";
        }
        try {
            if (!file.isEmpty()) {
                String filename = StringUtils.cleanPath(file.getOriginalFilename());
                Path path = Paths.get(uploadDir + filename);
                Files.copy(file.getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);
                ImagenRuta imagen = new ImagenRuta("/images/" + filename, ruta);
                imagenRutaRepository.save(imagen);
            }
        } catch (IOException e) {
            redirectAttributes.addFlashAttribute("error", "Error al guardar la imagen.");
        }
        return "redirect:/admin";
    }
    @GetMapping("/admin/eliminar-todas")
    public String eliminarTodasLasRutas(RedirectAttributes redirectAttributes) {
        rutaRepository.deleteAll();
        redirectAttributes.addFlashAttribute("success", "¡Todas las rutas y sus relaciones han sido eliminadas!");
        return "redirect:/admin";
    }
}