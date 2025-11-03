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

import com.ecomerce.ecomerce_crud.Models.Cliente;
import com.ecomerce.ecomerce_crud.Service.ClienteService;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    @GetMapping
    public ResponseEntity<List<Cliente>> listar() {
        List<Cliente> clientes = clienteService.listar();
        return ResponseEntity.ok(clientes);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable Integer id) {
        Cliente existente = clienteService.buscarPorId(id);
        if (existente != null) {
            return ResponseEntity.ok(existente);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Categoria con id " + id + " no encontrada");
        }
    }

    @PostMapping
    public ResponseEntity<Cliente> registrar(@RequestBody Cliente cliente) {
        return ResponseEntity.status(HttpStatus.CREATED).body(clienteService.registrar(cliente));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Integer id, @RequestBody Cliente cliente) {
        Cliente existente = clienteService.buscarPorId(id);
        if (existente == null)
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Cliente no encontrado");

        cliente.setIdCliente(id);
        return ResponseEntity.ok(clienteService.update(cliente));
    }

     @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Integer id) {
        Cliente existente = clienteService.buscarPorId(id);
        if (existente == null)
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Cliente no encontrado");

        clienteService.eliminarPorId(id);
        return ResponseEntity.ok("Cliente eliminado correctamente");
    }
}
