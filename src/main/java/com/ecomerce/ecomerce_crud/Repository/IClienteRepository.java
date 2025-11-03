package com.ecomerce.ecomerce_crud.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecomerce.ecomerce_crud.Models.Cliente;

public interface IClienteRepository extends JpaRepository <Cliente , Integer>{

}
