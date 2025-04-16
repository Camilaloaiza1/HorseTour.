package com.example.Repositorios;

import com.example.Entidades.RutaEntidad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RutaRepositorio extends JpaRepository<RutaEntidad, Long> {
}