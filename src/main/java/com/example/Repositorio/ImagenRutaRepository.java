package com.example.Repositorio;

import com.example.Entidad.ImagenRuta;
import com.example.Entidad.Ruta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ImagenRutaRepository extends JpaRepository<ImagenRuta, Long> {
    List<ImagenRuta> findByRutaId(Long rutaId);
}
