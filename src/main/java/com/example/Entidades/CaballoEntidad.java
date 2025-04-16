package com.example.Entidades;

import jakarta.persistence.*;

@Entity
@Table(name = "caballos")
public class CaballoEntidad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private int edad;

    @ManyToOne
    @JoinColumn(name = "ruta_id")
    private RutaEntidad ruta;

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public RutaEntidad getRuta() {
        return ruta;
    }

    public void setRuta(RutaEntidad ruta) {
        this.ruta = ruta;
    }
}
