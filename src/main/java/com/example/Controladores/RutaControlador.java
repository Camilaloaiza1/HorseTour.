package com.example.Controladores;

import com.example.Entidades.RutaEntidad;
import com.example.Repositorios.RutaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/rutas")
public class RutaControlador {

    @Autowired
    private RutaRepositorio rutaRepositorio;

    @GetMapping
    public List<RutaEntidad> obtenerTodasLasRutas() {
        return rutaRepositorio.findAll();
    }

    @GetMapping("/{id}")
    public Optional<RutaEntidad> obtenerRutaPorId(@PathVariable Long id) {
        return rutaRepositorio.findById(id);
    }

    @PostMapping
    public RutaEntidad agregarRuta(@RequestBody RutaEntidad ruta) {
        return rutaRepositorio.save(ruta);
    }

    @PutMapping("/{id}")
    public RutaEntidad actualizarRuta(@PathVariable Long id, @RequestBody RutaEntidad rutaDetalles) {
        return rutaRepositorio.findById(id).map(ruta -> {
            ruta.setNombre(rutaDetalles.getNombre());
            ruta.setDescripcion(rutaDetalles.getDescripcion());
            ruta.setPrecio(rutaDetalles.getPrecio());
            return rutaRepositorio.save(ruta);
        }).orElseThrow(() -> new RuntimeException("Ruta no encontrada"));
    }

    @DeleteMapping("/{id}")
    public void eliminarRuta(@PathVariable Long id) {
        rutaRepositorio.deleteById(id);
    }
}
