package com.restaurant.pos.repository;

import com.restaurant.pos.model.Mesero;
import org.springframework.stereotype.Repository;
import javax.persistence.TypedQuery;
import java.util.List;

@Repository
public class MeseroRepository extends GenericRepository<Mesero, Long> {

    public MeseroRepository() {
        super(Mesero.class);
    }

    @Override
    protected Long getEntityId(Mesero entity) {
        return entity.getId();
    }

    public List<Mesero> findActivos() {
        TypedQuery<Mesero> query = entityManager.createQuery(
                "SELECT m FROM Mesero m WHERE m.activo = true ORDER BY m.nombre, m.apellido",
                Mesero.class);
        return query.getResultList();
    }

    public Mesero findByCodigo(String codigo) {
        TypedQuery<Mesero> query = entityManager.createQuery(
                "SELECT m FROM Mesero m WHERE m.codigo = :codigo",
                Mesero.class);
        query.setParameter("codigo", codigo);
        List<Mesero> results = query.getResultList();
        return results.isEmpty() ? null : results.get(0);
    }
}