package com.cayapadeveloper.id.aplicacion2.springboot_id.services;

import java.util.List;
import java.util.stream.Collectors;

import com.cayapadeveloper.id.aplicacion2.springboot_id.models.Productos;
import com.cayapadeveloper.id.aplicacion2.springboot_id.repositorios.Repo_Productos;

public class Productos_Services {

    private Repo_Productos repositorio = new Repo_Productos();

    public List<Productos> findAll(){

     return repositorio.findAll().stream().map(p -> {
            // Aplicar un aumento del 50% al precio de cada producto
            Double precioTotal = p.getPrecio() * 1.50d;
            //Productos precioNuevo = new Productos(p.getIdProducto(), p.getNombre(), precioTotal.intValue());
            Productos newProductos = (Productos) p.clone();
            newProductos.setPrecio(precioTotal.intValue());
        return newProductos; // Clonar el objeto para evitar modificar el original
            // precioNuevo.setPrecio(precioTotal.intValue());
            // return precioNuevo; 
    }).collect(Collectors.toList());
    }

    public Productos buscaId(Long idProductos){

        return repositorio.buscaId(idProductos);
    }

}
