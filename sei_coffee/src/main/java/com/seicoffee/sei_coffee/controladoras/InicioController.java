package com.seicoffee.sei_coffee.controladoras;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class InicioController {
    @GetMapping("/")
    public String inicio() {
        return "inicio";
    }

    @GetMapping("/fotos-clientes")
    public String fotosClientes() {
        return "fotos-clientes";
    }
}
