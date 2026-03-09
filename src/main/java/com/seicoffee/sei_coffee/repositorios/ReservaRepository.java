package com.seicoffee.sei_coffee.repositorios;

import com.seicoffee.sei_coffee.modelos.Reserva;
import com.seicoffee.sei_coffee.modelos.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface ReservaRepository extends JpaRepository<Reserva, Long> {

    List<Reserva> findByUsuario(Usuario usuario);

    List<Reserva> findByFecha(LocalDate fecha);
}

