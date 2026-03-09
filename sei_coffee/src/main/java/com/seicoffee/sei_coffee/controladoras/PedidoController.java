package com.seicoffee.sei_coffee.controladoras;


import com.seicoffee.sei_coffee.modelos.Pedido;
import com.seicoffee.sei_coffee.modelos.DetallePedido;
import com.seicoffee.sei_coffee.repositorios.PedidoRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


import java.time.LocalDate;
import java.util.List;


@Controller
public class PedidoController {


    @Autowired
    private PedidoRepository pedidoRepository;


    @GetMapping("/carrito")
    public String verCarrito() {
        return "carrito";
    }


    @GetMapping("/checkout")
    public String checkout() {
        return "checkout";
    }


    @PostMapping("/pedido/realizar")
    public String realizarPedido(
            @RequestParam String nombre,
            @RequestParam String telefono,
            @RequestParam(required = false) String email,
            @RequestParam(defaultValue = "Sin indicaciones") String indicaciones,
            @RequestParam(defaultValue = "Lo antes posible") String horaRecogida,
            HttpSession session,
            RedirectAttributes redirectAttributes
    ) {
        // 1. Creamos la cabecera del pedido
        Pedido pedido = new Pedido();
        pedido.setNombreCliente(nombre);
        pedido.setTelefono(telefono);
        pedido.setEmail(email);
        pedido.setIndicaciones(indicaciones);
        pedido.setHoraRecogida(horaRecogida);
        pedido.setFecha(LocalDate.now());
        pedido.setEstado("PENDIENTE");
        pedido.setTipoEntrega("LOCAL");


        // 2. Recuperamos los productos del carrito que están guardados en la sesión
        List<DetallePedido> carrito = (List<DetallePedido>) session.getAttribute("carrito");


        if (carrito != null && !carrito.isEmpty()) {
            // EL BUCLE FOR: Vinculamos cada detalle con este pedido
            for (DetallePedido detalle : carrito) {
                detalle.setPedido(pedido);
            }
            // Añadimos la lista de detalles al pedido
            pedido.setDetalles(carrito);
        } else {
            // Si el carrito está vacío, redirigimos con error
            redirectAttributes.addFlashAttribute("error", "El carrito está vacío.");
            return "redirect:/carrito";
        }


        // 3. Guardamos todo (Pedido + Detalles gracias al CascadeType.ALL)
        pedidoRepository.save(pedido);


        // 4. Limpiamos el carrito de la sesión para que no aparezca en la siguiente compra
        session.removeAttribute("carrito");


        // 5. Mensaje de éxito
        redirectAttributes.addFlashAttribute("mensaje", "¡Pedido confirmado! Gracias por confiar en Sei Coffee.");


        return "redirect:/";
    }
}

