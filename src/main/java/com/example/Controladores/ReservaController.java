package com.example.Controladores;

import com.example.Entidad.Reserva;
import com.example.Entidad.Ruta;
import com.example.Repositorio.ReservaRepository;
import com.example.Repositorio.RutaRepository;
import com.example.Servicios.EmailService; // Asegúrate de que esta clase exista en tu proyecto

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

    @Autowired
    private EmailService emailService; // Nuevo: inyección del servicio de correo

    // Mostrar formulario de reserva de una ruta
    @GetMapping("/reserva/{id}")
    public String mostrarFormularioReserva(@PathVariable Long id, Model model) {
        Ruta ruta = rutaRepository.findById(id).orElse(null);
        model.addAttribute("ruta", ruta);
        return "reserva"; // Retorna la vista del formulario de reserva (reserva.html)
    }

    // Procesar y guardar una nueva reserva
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

        // Enviar correo de confirmación
        emailService.enviarConfirmacionReserva(
                correo,
                nombre,
                reserva.getFecha().toString(),
                ruta.getNombre() // Asumimos que la entidad Ruta tiene getNombre()
        );

        model.addAttribute("reserva", reserva);
        return "redirect:/reserva?rutaId=" + rutaId + "&reserva=ok";

    }

    @GetMapping("/Historial")
    public String verHistorialReservas(Model model) {
        model.addAttribute("reservas", reservaRepository.findAll());
        return "Historial"; // Retorna la vista del historial de reservas (Historial.html)
    }

    @GetMapping("/reserva")
    public String mostrarFormularioReserva(@RequestParam(required = false) Long rutaId,
                                           @RequestParam(required = false) String reserva,
                                           Model model) {
        if (rutaId != null) {
            Ruta ruta = rutaRepository.findById(rutaId).orElse(null);
            model.addAttribute("ruta", ruta);
        }

        model.addAttribute("reservaExitosa", "ok".equals(reserva));
        return "reserva"; // <-- nombre correcto de tu plantilla .html
    }

}