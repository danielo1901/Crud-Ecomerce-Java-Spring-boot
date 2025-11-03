package com.ecomerce.ecomerce_crud.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ecomerce.ecomerce_crud.Models.Categoria;

public interface CategoriaService {
    List<Categoria> listar();

    Categoria buscarPorId(Integer id);

    Categoria registrar(Categoria categoria);

    Categoria update(Categoria categoria);

    void eliminarPorId(Integer id);
}
