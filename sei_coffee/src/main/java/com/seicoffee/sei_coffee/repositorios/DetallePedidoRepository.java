package com.seicoffee.sei_coffee.repositorios;

import com.seicoffee.sei_coffee.modelos.DetallePedido;
import com.seicoffee.sei_coffee.modelos.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DetallePedidoRepository extends JpaRepository<DetallePedido, Long> {

    List<DetallePedido> findByPedido(Pedido pedido);
}

