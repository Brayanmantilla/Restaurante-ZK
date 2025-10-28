package com.restaurant.pos.service;

import com.restaurant.pos.model.EstadoMesa;
import com.restaurant.pos.model.Mesa;
import com.restaurant.pos.model.Mesero;
import com.restaurant.pos.repository.MesaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class MesaService {

    @Autowired
    private MesaRepository mesaRepository;

    public Mesa guardar(Mesa mesa) {
        return mesaRepository.save(mesa);
    }

    public Mesa buscarPorId(Long id) {
        return mesaRepository.findById(id);
    }

    public List<Mesa> listarTodas() {
        return mesaRepository.findAll();
    }

    public void eliminar(Long id) {
        mesaRepository.deleteById(id);
    }

    public List<Mesa> buscarPorEstado(EstadoMesa estado) {
        return mesaRepository.findByEstado(estado);
    }

    public void cambiarEstado(Long mesaId, EstadoMesa nuevoEstado) {
        Mesa mesa = mesaRepository.findById(mesaId);
        if (mesa != null) {
            mesa.setEstado(nuevoEstado);
            mesaRepository.save(mesa);
        }
    }

    public void asignarMesero(Long mesaId, Mesero mesero) {
        Mesa mesa = mesaRepository.findById(mesaId);
        if (mesa != null) {
            mesa.setMesero(mesero);
            mesaRepository.save(mesa);
        }
    }

    public void ocuparMesa(Long mesaId, Mesero mesero) {
        Mesa mesa = mesaRepository.findById(mesaId);
        if (mesa != null && mesa.getEstado() == EstadoMesa.DISPONIBLE) {
            mesa.setEstado(EstadoMesa.OCUPADA);
            mesa.setMesero(mesero);
            mesaRepository.save(mesa);
        }
    }

    public void liberarMesa(Long mesaId) {
        Mesa mesa = mesaRepository.findById(mesaId);
        if (mesa != null) {
            mesa.setEstado(EstadoMesa.DISPONIBLE);
            mesa.setMesero(null);
            mesaRepository.save(mesa);
        }
    }
}