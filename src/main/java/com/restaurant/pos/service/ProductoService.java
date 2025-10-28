package com.restaurant.pos.service;

import com.restaurant.pos.model.Categoria;
import com.restaurant.pos.model.Producto;
import com.restaurant.pos.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    public Producto guardar(Producto producto) {
        return productoRepository.save(producto);
    }

    public Producto buscarPorId(Long id) {
        return productoRepository.findById(id);
    }

    public List<Producto> listarTodos() {
        return productoRepository.findAll();
    }

    public List<Producto> listarDisponibles() {
        return productoRepository.findDisponibles();
    }

    public List<Producto> buscarPorCategoria(Categoria categoria) {
        return productoRepository.findByCategoria(categoria);
    }

    public List<Producto> buscarPorNombre(String nombre) {
        return productoRepository.buscarPorNombre(nombre);
    }

    public void eliminar(Long id) {
        productoRepository.deleteById(id);
    }

    public void cambiarDisponibilidad(Long id, Boolean disponible) {
        Producto producto = productoRepository.findById(id);
        if (producto != null) {
            producto.setDisponible(disponible);
            productoRepository.save(producto);
        }
    }
}
