package com.cayapadeveloper.id.aplicacion2.springboot_id.repositorios;

import java.util.Arrays;
import java.util.List;

import com.cayapadeveloper.id.aplicacion2.springboot_id.models.Productos;

public class Repo_Productos {

List<Productos> datos;

    public Repo_Productos(){
        this.datos = Arrays.asList(new Productos(1L, "Laptop Asus 1570", 500),
                                   new Productos(2L, "Torre Mixto Carmesi", 550),
                                   new Productos(3L, "Nothing a(2) Plus", 250),
                                   new Productos(4L, "TV 70 Sony", 700));
    }

    public List<Productos> findAll(){
        return datos;
    }

    public Productos buscaId(Long idProductos){
        return datos.stream()
        .filter(p->p.getIdProducto().equals(idProductos))
        .findFirst()
        .orElse(null);
    }
}
