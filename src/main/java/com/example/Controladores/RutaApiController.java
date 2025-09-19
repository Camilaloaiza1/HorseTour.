package com.example.Controladores;

import com.example.Entidad.Ruta;
import com.example.Repositorio.RutaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/rutas")
@CrossOrigin(origins = "*")
public class RutaApiController {

    @Autowired
    private RutaRepository rutaRepository;

    @GetMapping
    public List<Ruta> obtenerRutas() {
        return rutaRepository.findAll();
    }

    @PostMapping
    public Ruta agregarRuta(@RequestBody Ruta ruta) {
        return rutaRepository.save(ruta);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Ruta> actualizarRuta(@PathVariable Long id, @RequestBody Ruta rutaActualizada) {
        return rutaRepository.findById(id)
                .map(ruta -> {
                    ruta.setNombre(rutaActualizada.getNombre());
                    ruta.setDescripcion(rutaActualizada.getDescripcion());
                    ruta.setImagen(rutaActualizada.getImagen());
                    ruta.setDuracion(rutaActualizada.getDuracion());
                    ruta.setDificultad(rutaActualizada.getDificultad());
                    ruta.setPrecio(rutaActualizada.getPrecio());
                    return ResponseEntity.ok(rutaRepository.save(ruta));
                })
                .orElse(ResponseEntity.notFound().build());
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarRuta(@PathVariable Long id) {
        if (!rutaRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        rutaRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }
    @GetMapping("/{id}")
    public ResponseEntity<Ruta> obtenerRutaPorId(@PathVariable Long id) {
        Optional<Ruta> ruta = rutaRepository.findById(id);
        return ruta.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
