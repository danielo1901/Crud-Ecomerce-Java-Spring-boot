package com.ecomerce.ecomerce_crud.Service.Impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecomerce.ecomerce_crud.Models.Cliente;
import com.ecomerce.ecomerce_crud.Models.DetalleVenta;
import com.ecomerce.ecomerce_crud.Models.Producto;
import com.ecomerce.ecomerce_crud.Models.Venta;
import com.ecomerce.ecomerce_crud.Repository.IClienteRepository;
import com.ecomerce.ecomerce_crud.Repository.IDetalleVentaRepository;
import com.ecomerce.ecomerce_crud.Repository.IProductoRepository;
import com.ecomerce.ecomerce_crud.Repository.IVentaRepository;
import com.ecomerce.ecomerce_crud.Service.VentaService;

@Service
public class VentaServiceImpl implements VentaService{

    @Autowired
    private IVentaRepository ventaRepository;

    @Autowired
    private IClienteRepository clienteRepository;
    
    @Autowired
    private IDetalleVentaRepository detalleRepository;

    @Autowired
    private IProductoRepository productoRepository;

    @Override
    public List<Venta> listar() {
        return ventaRepository.findAll();
    }

    @Override
    public Venta buscarPorId(Integer id) {
        return ventaRepository.findById(id).orElse(null);
    }

    @Override
public Venta registrar(Venta venta) {
    // Validar cliente existente
    Cliente cliente = clienteRepository.findById(venta.getCliente().getIdCliente())
            .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
    venta.setCliente(cliente);

    // Guardar venta
    Venta nueva = ventaRepository.save(venta);

    // Procesar detalles
    if (venta.getDetalles() != null) {
        for (DetalleVenta d : venta.getDetalles()) {

            if (d.getProducto() == null || d.getProducto().getIdProducto() == null) {
                throw new RuntimeException("El producto o su id es nulo en el detalle");
            }

            Producto producto = productoRepository.findById(d.getProducto().getIdProducto())
                    .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

            if (producto.getStock() < d.getCantidad()) {
                throw new RuntimeException("Stock insuficiente para el producto: " + producto.getNombre());
            }

            // Actualizar stock
            producto.setStock(producto.getStock() - d.getCantidad());
            productoRepository.save(producto);

            // Asociar detalle con venta y producto
            d.setVenta(nueva);
            d.setProducto(producto);

            detalleRepository.save(d);
        }
    }

    return nueva;
}


}
