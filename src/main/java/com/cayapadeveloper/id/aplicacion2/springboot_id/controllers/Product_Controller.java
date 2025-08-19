package com.cayapadeveloper.id.aplicacion2.springboot_id.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cayapadeveloper.id.aplicacion2.springboot_id.models.Productos;
import com.cayapadeveloper.id.aplicacion2.springboot_id.services.Productos_Services;

@RestController
@RequestMapping("/api")
public class Product_Controller {

    private Productos_Services servicio = new Productos_Services();

    /**
     * Endpoint para obtener la lista de productos.
     * 
     * @return Lista de productos con un aumento del 50% en el precio.
     */
    @GetMapping()
    public List<Productos> ListaProductos() {
        // Llama al servicio para obtener la lista de productos
        return servicio.findAll();
    }

    @GetMapping("/{idProducto}")
    public Productos mostrar(@PathVariable Long idProducto) {

        return servicio.buscaId(idProducto);
    }
}
