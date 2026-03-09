package com.seicoffee.sei_coffee.servicios;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.seicoffee.sei_coffee.modelos.Reserva;
import com.seicoffee.sei_coffee.repositorios.ReservaRepository;

import java.time.LocalDate;
import java.util.List;

@Service
public class ReservaServicio {

    @Autowired
    private ReservaRepository reservaRepository;

    public Reserva guardarReserva(Reserva reserva) {
        reserva.setEstado("CONFIRMADA");
        return reservaRepository.save(reserva);
    }

    public List<Reserva> reservasPorFecha(LocalDate fecha) {
        return reservaRepository.findByFecha(fecha);
    }
}

