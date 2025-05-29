package com.example.Repositorio;

import com.example.Entidad.Ruta;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RutaRepository extends JpaRepository<Ruta, Long> {
    // Puedes agregar métodos personalizados si los necesitas más adelante
}

