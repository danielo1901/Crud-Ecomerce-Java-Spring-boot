package com.ecomerce.ecomerce_crud.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import com.ecomerce.ecomerce_crud.Models.Categoria;

import com.ecomerce.ecomerce_crud.Service.CategoriaService;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {

    @Autowired
    private CategoriaService categoriaService;

    @GetMapping
    public ResponseEntity<List<Categoria>> listar() {
        List<Categoria> categorias = categoriaService.listar();
        return ResponseEntity.ok(categorias);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable Integer id) {
        Categoria cat = categoriaService.buscarPorId(id);

        if (cat != null) {
            return ResponseEntity.ok(cat);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
            .body("Categoria con id " + id + " no encontrada");
        }
    }

    @PostMapping
    public ResponseEntity<Categoria> registrar(@RequestBody  Categoria categoria ){
        Categoria categoriasave = categoriaService.registrar(categoria);
        return ResponseEntity.status(HttpStatus.CREATED).body(categoriasave);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Integer id , @RequestBody  Categoria categoria){
        Categoria existente = categoriaService.buscarPorId(id);
        if (existente != null) {
            existente.setIdCategoria(id);
            Categoria actualizado = categoriaService.update(categoria);
            return ResponseEntity.ok(actualizado);
        }else{
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
            .body("No se puede Actualizar la Categoria con id " + id + " no existe");
        }
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Integer id){
        Categoria existente = categoriaService.buscarPorId(id);
        if (existente != null) {
            categoriaService.eliminarPorId(id);
            return ResponseEntity.ok("categoria eliminada correctamente");
        }else{
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
            .body("No se puede Eliminar la Categoria con id " + id + " no existe");
        }
    }
}
