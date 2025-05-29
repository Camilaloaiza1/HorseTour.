package com.example.Controladores;

import com.example.Entidad.Calificacion;
import com.example.Entidad.Ruta;
import com.example.Repositorio.CalificacionRepository;
import com.example.Repositorio.RutaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/calificaciones")
public class CalificacionController {

    @Autowired
    private CalificacionRepository calificacionRepository;

    @Autowired
    private RutaRepository rutaRepository;

    @PostMapping("/agregar/{rutaId}")
    public String agregarCalificacion(@PathVariable Long rutaId,
                                      @RequestParam int puntuacion,
                                      @RequestParam String comentario) {

        Ruta ruta = rutaRepository.findById(rutaId)
                .orElseThrow(() -> new IllegalArgumentException("Ruta no encontrada"));

        Calificacion calificacion = new Calificacion();
        calificacion.setRuta(ruta);
        calificacion.setPuntuacion(puntuacion);
        calificacion.setComentario(comentario);

        calificacionRepository.save(calificacion);

        // Redirige al detalle de la ruta + popup de éxito
        return "redirect:/ruta/" + rutaId + "?success";
    }

}
