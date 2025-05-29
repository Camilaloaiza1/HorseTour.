package com.example.Repositorio;

import com.example.Entidad.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReservaRepository extends JpaRepository<Reserva, Long> {
    void deleteByRutaId(Long rutaId);
    List<Reserva> findByRutaId(Long rutaId);


}
