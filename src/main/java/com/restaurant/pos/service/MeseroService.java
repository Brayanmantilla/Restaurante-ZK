package com.restaurant.pos.service;

import com.restaurant.pos.model.Mesero;
import com.restaurant.pos.repository.MeseroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class MeseroService {

    @Autowired
    private MeseroRepository meseroRepository;

    public Mesero guardar(Mesero mesero) {
        return meseroRepository.save(mesero);
    }

    public Mesero buscarPorId(Long id) {
        return meseroRepository.findById(id);
    }

    public List<Mesero> listarTodos() {
        return meseroRepository.findAll();
    }

    public List<Mesero> listarActivos() {
        return meseroRepository.findActivos();
    }

    public Mesero buscarPorCodigo(String codigo) {
        return meseroRepository.findByCodigo(codigo);
    }

    public void eliminar(Long id) {
        meseroRepository.deleteById(id);
    }
}