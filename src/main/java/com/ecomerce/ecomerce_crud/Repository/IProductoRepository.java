package com.ecomerce.ecomerce_crud.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecomerce.ecomerce_crud.Models.Producto;

public interface IProductoRepository extends JpaRepository <Producto , Integer>{

}
