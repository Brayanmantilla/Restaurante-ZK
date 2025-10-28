package com.restaurant.pos.service;

import com.restaurant.pos.model.*;
import com.restaurant.pos.repository.OrdenRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class OrdenService {

    @Autowired
    private OrdenRepository ordenRepository;

    @Autowired
    private MesaService mesaService;

    public Orden crearOrden(Mesa mesa, Mesero mesero) {
        // Verificar si ya existe una orden activa para la mesa
        Orden ordenExistente = ordenRepository.findOrdenActivaByMesa(mesa);
        if (ordenExistente != null) {
            return ordenExistente;
        }

        Orden orden = new Orden();
        orden.setNumeroOrden(ordenRepository.generarNumeroOrden());
        orden.setMesa(mesa);
        orden.setMesero(mesero);
        orden.setFechaHora(LocalDateTime.now());
        orden.setEstado(EstadoOrden.PENDIENTE);
        orden.setSubtotal(BigDecimal.ZERO);
        orden.setImpuesto(BigDecimal.ZERO);
        orden.setPropina(BigDecimal.ZERO);
        orden.setTotal(BigDecimal.ZERO);

        // Ocupar la mesa
        mesaService.ocuparMesa(mesa.getId(), mesero);

        return ordenRepository.save(orden);
    }

    public Orden agregarProducto(Long ordenId, Producto producto, Integer cantidad, String notas) {
        Orden orden = ordenRepository.findById(ordenId);
        if (orden == null) {
            throw new RuntimeException("Orden no encontrada");
        }

        DetalleOrden detalle = new DetalleOrden();
        detalle.setProducto(producto);
        detalle.setCantidad(cantidad);
        detalle.setPrecioUnitario(producto.getPrecio());
        detalle.setNotas(notas);
        detalle.setEstado(EstadoDetalle.PENDIENTE);

        orden.agregarDetalle(detalle);
        return ordenRepository.save(orden);
    }

    public Orden removerProducto(Long ordenId, Long detalleId) {
        Orden orden = ordenRepository.findById(ordenId);
        if (orden == null) {
            throw new RuntimeException("Orden no encontrada");
        }

        DetalleOrden detalle = orden.getDetalles().stream()
                .filter(d -> d.getId().equals(detalleId))
                .findFirst()
                .orElse(null);

        if (detalle != null) {
            orden.removerDetalle(detalle);
        }

        return ordenRepository.save(orden);
    }

    public Orden actualizarCantidad(Long ordenId, Long detalleId, Integer nuevaCantidad) {
        Orden orden = ordenRepository.findById(ordenId);
        if (orden == null) {
            throw new RuntimeException("Orden no encontrada");
        }

        DetalleOrden detalle = orden.getDetalles().stream()
                .filter(d -> d.getId().equals(detalleId))
                .findFirst()
                .orElse(null);

        if (detalle != null) {
            detalle.setCantidad(nuevaCantidad);
            orden.calcularTotales();
        }

        return ordenRepository.save(orden);
    }

    public Orden cambiarEstado(Long ordenId, EstadoOrden nuevoEstado) {
        Orden orden = ordenRepository.findById(ordenId);
        if (orden == null) {
            throw new RuntimeException("Orden no encontrada");
        }

        orden.setEstado(nuevoEstado);
        return ordenRepository.save(orden);
    }

    public Orden agregarPropina(Long ordenId, BigDecimal propina) {
        Orden orden = ordenRepository.findById(ordenId);
        if (orden == null) {
            throw new RuntimeException("Orden no encontrada");
        }

        orden.setPropina(propina);
        orden.calcularTotales();
        return ordenRepository.save(orden);
    }

    public Orden procesarPago(Long ordenId, String metodoPago) {
        Orden orden = ordenRepository.findById(ordenId);
        if (orden == null) {
            throw new RuntimeException("Orden no encontrada");
        }

        orden.setEstado(EstadoOrden.PAGADA);
        orden.setMetodoPago(metodoPago);
        orden.setFechaPago(LocalDateTime.now());

        // Liberar la mesa
        mesaService.liberarMesa(orden.getMesa().getId());

        return ordenRepository.save(orden);
    }

    public Orden buscarPorId(Long id) {
        return ordenRepository.findById(id);
    }

    public Orden buscarOrdenActivaPorMesa(Mesa mesa) {
        return ordenRepository.findOrdenActivaByMesa(mesa);
    }

    public List<Orden> listarOrdenesDelDia() {
        return ordenRepository.findOrdenesDelDia();
    }

    public List<Orden> buscarPorEstado(EstadoOrden estado) {
        return ordenRepository.findByEstado(estado);
    }
}
