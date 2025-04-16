package com.example.Contraladores;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@Slf4j
public class ControladorREST {

    // Mapea la ruta principal (/) a index.html
    @GetMapping("/")
    public String comienzo() {
        return "index";
    }


    @GetMapping("/Nosotros")
    public String Nosotros() {
        return "Nosotros";
    }



    @GetMapping("/Reservas")
    public String Reservas() {
        return "Reservas";
    }


    @GetMapping("/Rutas")
    public String Rutas() {
        return "Rutas";
    }
    @GetMapping("/Caballos")
    public String Caballos() {
        return "Caballos";
    }

    @GetMapping("/Contacto")
    public String Contacto() {
        return "Contacto";
    }
    @GetMapping("/Gestion_Caballos")
    public String Gestion_Caballos() {
        return "Gestion_Caballos";
    }
    @GetMapping("/Gestion_Rutas")
    public String Gestion_Rutas() {
        return "Gestion_Rutas";
    }
    @GetMapping("/Vista_admin")
    public String Vista_admin() {
        return "Vista_admin";
    }
    @GetMapping("/rutaamor")
    public String rutaamor() {
        return "rutaamor";
    }




}

