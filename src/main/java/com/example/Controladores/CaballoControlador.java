package com.example.Controladores;

import com.example.Entidades.CaballoEntidad;
import com.example.Repositorios.CaballoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/caballos")
public class CaballoControlador {

    @Autowired
    private CaballoRepositorio caballoRepositorio;

    @GetMapping
    public List<CaballoEntidad> obtenerTodosLosCaballos() {
        return caballoRepositorio.findAll();
    }

    @GetMapping("/{id}")
    public Optional<CaballoEntidad> obtenerCaballoPorId(@PathVariable Long id) {
        return caballoRepositorio.findById(id);
    }

    @PostMapping
    public CaballoEntidad agregarCaballo(@RequestBody CaballoEntidad caballo) {
        return caballoRepositorio.save(caballo);
    }

    @PutMapping("/{id}")
    public CaballoEntidad actualizarCaballo(@PathVariable Long id, @RequestBody CaballoEntidad caballoDetalles) {
        return caballoRepositorio.findById(id).map(caballo -> {
            caballo.setNombre(caballoDetalles.getNombre());
            caballo.setEdad(caballoDetalles.getEdad());
            caballo.setRuta(caballoDetalles.getRuta());
            return caballoRepositorio.save(caballo);
        }).orElseThrow(() -> new RuntimeException("Caballo no encontrado"));
    }

    @DeleteMapping("/{id}")
    public void eliminarCaballo(@PathVariable Long id) {
        caballoRepositorio.deleteById(id);
    }
}
