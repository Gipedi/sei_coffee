package com.seicoffee.sei_coffee.controladoras;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.seicoffee.sei_coffee.servicios.ProductoServicio;

@Controller
public class ProductoController {

    @Autowired
    private ProductoServicio productoServicio;

    @GetMapping("/carta")
    public String verCarta(Model model) {

        model.addAttribute("cafeEspecialidad",
            productoServicio.findByCategoria("CAFÉ DE ESPECIALIDAD"));

        model.addAttribute("cafeSabor",
            productoServicio.findByCategoria("CAFÉ CON SABOR"));

        model.addAttribute("matcha",
            productoServicio.findByCategoria("MATCHA"));

        model.addAttribute("chai",
            productoServicio.findByCategoria("CHAI"));
        
        model.addAttribute("tesInfusiones",
            productoServicio.findByCategoria("TÉS E INFUSIONES"));

        model.addAttribute("batidos",
            productoServicio.findByCategoria("BATIDOS"));

        model.addAttribute("smoothiesGranizados",
            productoServicio.findByCategoria("SMOOTHIES Y GRANIZADOS"));

        model.addAttribute("refrescosCervezas",
            productoServicio.findByCategoria("REFRESCOS Y CERVEZAS"));

        model.addAttribute("vinos",
            productoServicio.findByCategoria("VINOS"));

        model.addAttribute("otros",
            productoServicio.findByCategoria("OTROS"));

        model.addAttribute("brunch",
            productoServicio.findByCategoria("BRUNCH"));

        model.addAttribute("tostas",
            productoServicio.findByCategoria("tostas"));

        model.addAttribute("sandwich",
            productoServicio.findByCategoria("SÁNDWICH"));

        model.addAttribute("croissant",
            productoServicio.findByCategoria("CROISSANT"));

        model.addAttribute("croffles",
            productoServicio.findByCategoria("CROFFLES"));

        model.addAttribute("tortitas",
            productoServicio.findByCategoria("TORTITAS"));

        model.addAttribute("tostaFrancesa",
            productoServicio.findByCategoria("TOSTA FRANCESA"));

        model.addAttribute("pasteleriaArtesanal",
            productoServicio.findByCategoria("PASTELERÍA ARTESANAL"));

        model.addAttribute("bowl",
            productoServicio.findByCategoria("BOWL"));

        return "carta";
    }
}


