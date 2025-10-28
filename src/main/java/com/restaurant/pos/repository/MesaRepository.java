package com.restaurant.pos.repository;

import com.restaurant.pos.model.EstadoMesa;
import com.restaurant.pos.model.Mesa;
import org.springframework.stereotype.Repository;
import javax.persistence.TypedQuery;
import java.util.List;

@Repository
public class MesaRepository extends GenericRepository<Mesa, Long> {

    public MesaRepository() {
        super(Mesa.class);
    }

    @Override
    protected Long getEntityId(Mesa entity) {
        return entity.getId();
    }

    public List<Mesa> findByEstado(EstadoMesa estado) {
        TypedQuery<Mesa> query = entityManager.createQuery(
                "SELECT m FROM Mesa m WHERE m.estado = :estado ORDER BY m.numero", Mesa.class);
        query.setParameter("estado", estado);
        return query.getResultList();
    }

    public Mesa findByNumero(Integer numero) {
        TypedQuery<Mesa> query = entityManager.createQuery(
                "SELECT m FROM Mesa m WHERE m.numero = :numero", Mesa.class);
        query.setParameter("numero", numero);
        List<Mesa> results = query.getResultList();
        return results.isEmpty() ? null : results.get(0);
    }

    public List<Mesa> findDisponibles() {
        return findByEstado(EstadoMesa.DISPONIBLE);
    }
}