package com.seicoffee.sei_coffee.controladoras;

import com.seicoffee.sei_coffee.modelos.Reserva;
import com.seicoffee.sei_coffee.repositorios.ReservaRepository;

import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class ReservaController {

    @Autowired
    private ReservaRepository reservaRepository;

    @GetMapping("/reserva")
    public String mostrarFormularioReserva() {
        return "reserva"; // reserva.html en templates
    }

    @PostMapping("/reserva/guardar")
    public String guardarReserva(
            @RequestParam String nombre,
            @RequestParam String fecha,
            @RequestParam String hora,
            @RequestParam int numeroPersonas,
            RedirectAttributes redirectAttributes
    ) {

        Reserva reserva = new Reserva();
        reserva.setNombre(nombre);
        reserva.setFecha(LocalDate.parse(fecha));
        reserva.setHora(LocalTime.parse(hora));
        reserva.setNumeroPersonas(numeroPersonas);
        reserva.setEstado("CONFIRMADA");

        reservaRepository.save(reserva);

        redirectAttributes.addFlashAttribute(
                "mensaje",
                "✅ Reserva realizada correctamente"
        );

        return "redirect:/reserva";
    }
}


