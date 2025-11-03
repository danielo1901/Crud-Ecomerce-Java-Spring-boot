package com.ecomerce.ecomerce_crud.Service.Impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecomerce.ecomerce_crud.Models.Producto;
import com.ecomerce.ecomerce_crud.Repository.IProductoRepository;
import com.ecomerce.ecomerce_crud.Service.ProductoService;
@Service
public class ProductoServiceImpl implements ProductoService{

    @Autowired
    private IProductoRepository productoRepository;

    @Override
    public List<Producto> listar() {
        return productoRepository.findAll();
    }

    @Override
    public Producto buscarPorId(Integer id) {
       return productoRepository.findById(id).orElse(null);
    }

    @Override
    public Producto registrar(Producto producto) {
       return productoRepository.save(producto);
    }

    @Override
    public Producto update(Producto producto) {
        return productoRepository.save(producto);
    }

    @Override
    public void eliminarPorId(Integer id) {
       productoRepository.deleteById(id);
    }

}
