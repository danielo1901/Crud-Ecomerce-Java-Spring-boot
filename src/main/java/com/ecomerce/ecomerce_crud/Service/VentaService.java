package com.ecomerce.ecomerce_crud.Service;

import java.util.List;

import com.ecomerce.ecomerce_crud.Models.Venta;

public interface VentaService {
    List<Venta> listar();

    Venta buscarPorId(Integer id);

    Venta registrar(Venta venta);
}
