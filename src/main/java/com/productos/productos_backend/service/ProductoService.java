package com.productos.productos_backend.service;


import com.productos.productos_backend.entity.Producto;
import com.productos.productos_backend.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    // GET - Obtener todos los productos
    public List<Producto> obtenerTodos() {
        return productoRepository.findAll();
    }

    // GET - Obtener producto por ID
    public Optional<Producto> obtenerPorId(Long id) {
        return productoRepository.findById(id);
    }

    // POST - Crear producto
    public Producto crear(Producto producto) throws Exception {
        try {
            if(producto.getPrice() == null || producto.getPrice()  <= 0){
                throw new Exception("El precio debe ser mayor a 0");
            }
            return productoRepository.save(producto);
        } catch (Exception e) {
            throw e;
        }
    }

    // PUT - Actualizar producto
    public Producto actualizar(Long id, Producto productoActualizado) {
        return productoRepository.findById(id)
                .map(producto -> {
                    producto.setTitle(productoActualizado.getTitle());
                    producto.setPrice(productoActualizado.getPrice());
                    producto.setDescription(productoActualizado.getDescription());
                    producto.setCategory(productoActualizado.getCategory());
                    return productoRepository.save(producto);
                })
                .orElseGet(() -> {
                    productoActualizado.setId(id);
                    return productoRepository.save(productoActualizado);
                });
    }

    // DELETE - Eliminar producto
    public void eliminar(Long id) {
        productoRepository.deleteById(id);
    }
}
