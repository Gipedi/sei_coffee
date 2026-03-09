package com.seicoffee.sei_coffee.servicios;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.seicoffee.sei_coffee.modelos.DetallePedido;
import com.seicoffee.sei_coffee.modelos.Pedido;
import com.seicoffee.sei_coffee.modelos.Usuario;
import com.seicoffee.sei_coffee.repositorios.PedidoRepository;


import java.time.LocalDate;
import java.util.List;


@Service
public class PedidoServicio {


    @Autowired
    private PedidoRepository pedidoRepository;


    // Modificamos el método para que acepte los datos del checkout
    public Pedido crearPedido(String nombre, String telefono, String email, String indicaciones, String horaRecogida, List<DetallePedido> detalles) {
        Pedido pedido = new Pedido();
        pedido.setNombreCliente(nombre);
        pedido.setTelefono(telefono);
        pedido.setEmail(email);
        pedido.setIndicaciones(indicaciones);
        pedido.setHoraRecogida(horaRecogida);
        pedido.setFecha(LocalDate.now());
        pedido.setTipoEntrega("LOCAL");
        pedido.setEstado("PENDIENTE");


        // Vinculamos los detalles con el pedido
        if (detalles != null) {
            for (DetallePedido detalle : detalles) {
                detalle.setPedido(pedido);
            }
            pedido.setDetalles(detalles);
        }


        return pedidoRepository.save(pedido);
    }


    public List<Pedido> pedidosPorUsuario(Usuario usuario) {
        return pedidoRepository.findByUsuario(usuario);
    }
}







