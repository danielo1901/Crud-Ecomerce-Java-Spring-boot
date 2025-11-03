package com.ecomerce.ecomerce_crud.Service.Impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecomerce.ecomerce_crud.Models.Cliente;
import com.ecomerce.ecomerce_crud.Repository.IClienteRepository;
import com.ecomerce.ecomerce_crud.Service.ClienteService;

@Service
public  class ClienteServiceImpl implements ClienteService{

    @Autowired
    private IClienteRepository clienteRepository;


    @Override
    public List<Cliente> listar() {
        return clienteRepository.findAll();
    }

    @Override
    public Cliente buscarPorId(Integer id) {
       return clienteRepository.findById(id).orElse(null);
    }

    @Override
    public Cliente registrar(Cliente cliente) {
       return clienteRepository.save(cliente);
    }

    @Override
    public Cliente update(Cliente cliente) {
       return clienteRepository.save(cliente);
    }

    @Override
    public void eliminarPorId(Integer id) {
        clienteRepository.deleteById(id);
    }

}
