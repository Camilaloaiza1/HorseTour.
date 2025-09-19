package com.example.Controladores;

import com.example.Entidad.ImagenRuta;
import com.example.Entidad.Ruta;
import com.example.Repositorio.ImagenRutaRepository;
import com.example.Repositorio.RutaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Controller
@RequestMapping("/imagenes")
public class ControladorImagenRuta {

    private static final String UPLOAD_DIR = "src/main/resources/static/images/";

    @Autowired
    private RutaRepository rutaRepository;

    @Autowired
    private ImagenRutaRepository imagenRutaRepository;

    // Subir imágenes a una ruta
    @PostMapping("/subir/{idRuta}")
    public String subirImagenes(@PathVariable Long idRuta,
                                @RequestParam("imagenes") List<MultipartFile> archivos,
                                RedirectAttributes redirectAttributes) {
        Optional<Ruta> rutaOpt = rutaRepository.findById(idRuta);
        if (rutaOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Ruta no encontrada.");
            return "redirect:/admin";
        }

        Ruta ruta = rutaOpt.get();

        for (MultipartFile archivo : archivos) {
            if (!archivo.isEmpty()) {
                try {
                    String nombre = UUID.randomUUID() + "_" + archivo.getOriginalFilename();
                    Path rutaArchivo = Paths.get(UPLOAD_DIR + nombre);
                    Files.createDirectories(rutaArchivo.getParent());
                    Files.write(rutaArchivo, archivo.getBytes());

                    ImagenRuta imagen = new ImagenRuta(nombre, ruta);
                    imagenRutaRepository.save(imagen);
                } catch (IOException e) {
                    e.printStackTrace();
                    redirectAttributes.addFlashAttribute("error", "Error al subir las imágenes");
                    return "redirect:/admin";
                }
            }
        }

        redirectAttributes.addFlashAttribute("success", "Imágenes subidas correctamente");
        return "redirect:/imagenes/galeria/" + idRuta;
    }

    // Ver una imagen (para mostrar en la galería)
    @GetMapping("/ver/{nombre}")
    public ResponseEntity<Resource> verImagen(@PathVariable String nombre) throws IOException {
        Path rutaImagen = Paths.get(UPLOAD_DIR + nombre);
        if (!Files.exists(rutaImagen)) {
            return ResponseEntity.notFound().build();
        }

        Resource recurso = new UrlResource(rutaImagen.toUri());
        // Detectar el tipo MIME real sería mejor, pero por defecto JPEG
        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_JPEG)
                .body(recurso);
    }

    // Mostrar la galería de una ruta
    @GetMapping("/galeria/{id}")
    public String verGaleria(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        Ruta ruta = rutaRepository.findById(id).orElse(null);
        if (ruta == null) {
            redirectAttributes.addFlashAttribute("error", "La ruta no existe.");
            return "redirect:/";
        }
        List<ImagenRuta> imagenes = imagenRutaRepository.findByRutaId(id);
        model.addAttribute("imagenes", imagenes);
        model.addAttribute("nombreRuta", ruta.getNombre());
        return "galeriaRuta";
    }
}