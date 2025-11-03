package com.ecomerce.ecomerce_crud.Service.Impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecomerce.ecomerce_crud.Models.Categoria;
import com.ecomerce.ecomerce_crud.Repository.ICategoriaRepository;
import com.ecomerce.ecomerce_crud.Service.CategoriaService;
@Service
public class CategoriaServiceImpl implements CategoriaService{

    @Autowired
    private ICategoriaRepository categoriaRepository;

    @Override
    public List<Categoria> listar() {
       return categoriaRepository.findAll();
    }

    @Override
    public Categoria buscarPorId(Integer id) {
        return categoriaRepository.findById(id).orElse(null);
    }

    @Override
    public Categoria registrar(Categoria categoria) {
       return categoriaRepository.save(categoria);
    }

    @Override
    public Categoria update(Categoria categoria) {
        return categoriaRepository.save(categoria);
    }

    @Override
    public void eliminarPorId(Integer id) {
       categoriaRepository.deleteById(id);
    }

}
