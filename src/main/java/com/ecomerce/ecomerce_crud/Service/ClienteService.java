package com.ecomerce.ecomerce_crud.Service;

import java.util.List;

import com.ecomerce.ecomerce_crud.Models.Cliente;



public interface ClienteService {
    List<Cliente> listar();

    Cliente buscarPorId(Integer id);

    Cliente registrar(Cliente cliente);

    Cliente update(Cliente cliente);

    void eliminarPorId(Integer id);
}
