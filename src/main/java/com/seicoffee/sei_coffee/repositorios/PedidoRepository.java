package com.seicoffee.sei_coffee.repositorios;


import com.seicoffee.sei_coffee.modelos.Pedido;
import com.seicoffee.sei_coffee.modelos.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.List;


public interface PedidoRepository extends JpaRepository<Pedido, Long> {


    List<Pedido> findByUsuario(Usuario usuario);


    List<Pedido> findByEstado(String estado);
}





