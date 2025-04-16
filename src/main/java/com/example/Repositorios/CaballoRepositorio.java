package com.example.Repositorios;

import com.example.Entidades.CaballoEntidad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CaballoRepositorio extends JpaRepository<CaballoEntidad, Long> {
}
