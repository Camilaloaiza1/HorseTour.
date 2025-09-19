package com.example.Entidad;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "rutas")
public class Ruta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    @Column(length = 2000)
    private String descripcion;

    private String imagen; // Imagen principal de la ruta

    private String duracion;

    private String dificultad;

    private double precio;




    // Constructores
    public Ruta() {}

    @OneToMany(mappedBy = "ruta", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<ImagenRuta> imagenes;


// getter y setter para imagenes

    // Getters y setters
    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }

    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }

    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getImagen() { return imagen; }

    public void setImagen(String imagen) { this.imagen = imagen; }

    public String getDuracion() { return duracion; }

    public void setDuracion(String duracion) { this.duracion = duracion; }

    public String getDificultad() { return dificultad; }

    public void setDificultad(String dificultad) { this.dificultad = dificultad; }

    public double getPrecio() { return precio; }

    public void setPrecio(double precio) { this.precio = precio; }
}



