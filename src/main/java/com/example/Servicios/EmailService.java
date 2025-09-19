package com.example.Servicios;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void enviarConfirmacionReserva(String destinatario, String nombreUsuario, String fechaReserva, String nombreRuta) {
        SimpleMailMessage mensaje = new SimpleMailMessage();
        mensaje.setTo(destinatario);
        mensaje.setSubject("Confirmación de tu reserva en HorseTour");

        String cuerpo = "Hola " + nombreUsuario + ",\n\n"
                + "Tu reserva ha sido registrada con éxito para la ruta: " + nombreRuta + ".\n"
                + "Fecha de la reserva: " + fechaReserva + ".\n\n"
                + "Gracias por usar HorseTour. ¡Te esperamos!\n\n"
                + "Equipo HorseTour";

        mensaje.setText(cuerpo);
        mailSender.send(mensaje);
    }
}
