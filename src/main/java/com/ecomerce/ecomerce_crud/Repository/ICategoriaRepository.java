package com.ecomerce.ecomerce_crud.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecomerce.ecomerce_crud.Models.Categoria;

public interface ICategoriaRepository extends JpaRepository <Categoria , Integer>{

}
