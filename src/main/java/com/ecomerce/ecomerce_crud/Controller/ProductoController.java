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
import com.ecomerce.ecomerce_crud.Models.Producto;
import com.ecomerce.ecomerce_crud.Service.CategoriaService;
import com.ecomerce.ecomerce_crud.Service.ProductoService;


@RestController
@RequestMapping("/productos")
public class ProductoController {

    @Autowired
    private ProductoService productoService;


    @GetMapping
    public ResponseEntity<List<Producto>> listar() {
        List<Producto> productos = productoService.listar();
        return ResponseEntity.ok(productos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable Integer id) {
        Producto pro = productoService.buscarPorId(id);

        if (pro != null) {
            return ResponseEntity.ok(pro);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
            .body("Categoria con id " + id + " no encontrada");
        }
    }

    @PostMapping
    public ResponseEntity<Producto> registrar(@RequestBody  Producto producto ){
        Producto productosave = productoService.registrar(producto);
        return ResponseEntity.status(HttpStatus.CREATED).body(productosave);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Integer id , @RequestBody  Producto producto){
        Producto existente = productoService.buscarPorId(id);
        if (existente != null) {
            existente.setIdProducto(id);
            Producto actualizado = productoService.update(producto);
            return ResponseEntity.ok(actualizado);
        }else{
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
            .body("No se puede Actualizar la Categoria con id " + id + " no existe");
        }
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Integer id){
        Producto existente = productoService.buscarPorId(id);
        if (existente != null) {
            productoService.eliminarPorId(id);
            return ResponseEntity.ok("categoria eliminada correctamente");
        }else{
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
            .body("No se puede Eliminar la Categoria con id " + id + " no existe");
        }
    }
}
