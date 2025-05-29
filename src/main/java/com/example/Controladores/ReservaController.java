package com.example.Controladores;

import com.example.Entidad.Reserva;
import com.example.Entidad.Ruta;
import com.example.Repositorio.ReservaRepository;
import com.example.Repositorio.RutaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

@Controller
public class ReservaController {

    @Autowired
    private RutaRepository rutaRepository;

    @Autowired
    private ReservaRepository reservaRepository;


    // Mostrar formulario de reserva de una ruta

    @GetMapping("/reserva/{id}")
    public String mostrarFormularioReserva(@PathVariable Long id, Model model) {
        Ruta ruta = rutaRepository.findById(id).orElse(null);
        model.addAttribute("ruta", ruta);
        return "reserva"; // Retorna la vista del formulario de reserva (reserva.html)
    }

    // ========================================
    // Procesar y guardar una nueva reserva
    // ========================================
    @PostMapping("/procesar-reserva")
    public String procesarReserva(@RequestParam Long rutaId,
                                  @RequestParam String nombre,
                                  @RequestParam String correo,
                                  @RequestParam String fecha,
                                  Model model) {

        Ruta ruta = rutaRepository.findById(rutaId).orElse(null);

        if (ruta == null) {
            model.addAttribute("error", "La ruta seleccionada no existe.");
            return "error"; // Redirige a página de error si la ruta no existe
        }

        Reserva reserva = new Reserva();
        reserva.setRuta(ruta);
        reserva.setNombre(nombre);
        reserva.setCorreo(correo);

        try {
            LocalDate fechaReserva = LocalDate.parse(fecha);
            reserva.setFecha(fechaReserva);
        } catch (DateTimeParseException e) {
            model.addAttribute("error", "La fecha proporcionada no es válida.");
            return "error"; // Redirige a página de error si la fecha es inválida
        }

        reservaRepository.save(reserva);

        model.addAttribute("reserva", reserva);
        return "confirmacion-reserva"; // Redirige a página de confirmación de reserva
    }

    // ========================================
    // Mostrar historial de reservas
    // ========================================
    @GetMapping("/Historial")
    public String verHistorialReservas(Model model) {
        model.addAttribute("reservas", reservaRepository.findAll());
        return "Historial"; // Retorna la vista del historial de reservas (Historial.html)
    }
}
