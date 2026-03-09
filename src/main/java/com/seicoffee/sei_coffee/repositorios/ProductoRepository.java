package com.seicoffee.sei_coffee.repositorios;

import com.seicoffee.sei_coffee.modelos.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

    List<Producto> findByCategoria(String categoria);

    List<Producto> findByCategoriaAndActivoTrue(String categoria);
}

