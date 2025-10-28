package com.restaurant.pos.repository;

import com.restaurant.pos.model.Categoria;
import org.springframework.stereotype.Repository;
import javax.persistence.TypedQuery;
import java.util.List;

@Repository
public class CategoriaRepository extends GenericRepository<Categoria, Long> {

    public CategoriaRepository() {
        super(Categoria.class);
    }

    @Override
    protected Long getEntityId(Categoria entity) {
        return entity.getId();
    }

    public List<Categoria> findActivas() {
        TypedQuery<Categoria> query = entityManager.createQuery(
                "SELECT c FROM Categoria c WHERE c.activo = true ORDER BY c.nombre",
                Categoria.class);
        return query.getResultList();
    }
}
