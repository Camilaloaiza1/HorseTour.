package com.example.Repositorio;

import com.example.Entidad.Calificacion;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CalificacionRepository extends JpaRepository<Calificacion, Long> {
    List<Calificacion> findByRutaId(Long rutaId);
//    @Modifying
//    @Transactional
//    @Query("DELETE FROM Calificacion c WHERE c.ruta.id = :rutaId")
    void deleteByRutaId(Long rutaId);

}
