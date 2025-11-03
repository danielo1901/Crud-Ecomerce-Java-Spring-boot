package com.ecomerce.ecomerce_crud.Service;

import java.util.List;


import com.ecomerce.ecomerce_crud.Models.Producto;

public interface ProductoService {
    List<Producto> listar();

    Producto buscarPorId(Integer id);

    Producto registrar(Producto producto);

    Producto update(Producto producto);

    void eliminarPorId(Integer id);
}
