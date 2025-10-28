package com.restaurant.pos.repository;

import com.restaurant.pos.model.Categoria;
import com.restaurant.pos.model.Producto;
import org.springframework.stereotype.Repository;
import javax.persistence.TypedQuery;
import java.util.List;

@Repository
public class ProductoRepository extends GenericRepository<Producto, Long> {

    public ProductoRepository() {
        super(Producto.class);
    }

    @Override
    protected Long getEntityId(Producto entity) {
        return entity.getId();
    }

    public List<Producto> findByCategoria(Categoria categoria) {
        TypedQuery<Producto> query = entityManager.createQuery(
                "SELECT p FROM Producto p WHERE p.categoria = :categoria AND p.disponible = true ORDER BY p.nombre",
                Producto.class);
        query.setParameter("categoria", categoria);
        return query.getResultList();
    }

    public List<Producto> findDisponibles() {
        TypedQuery<Producto> query = entityManager.createQuery(
                "SELECT p FROM Producto p WHERE p.disponible = true ORDER BY p.categoria.nombre, p.nombre",
                Producto.class);
        return query.getResultList();
    }

    public List<Producto> buscarPorNombre(String nombre) {
        TypedQuery<Producto> query = entityManager.createQuery(
                "SELECT p FROM Producto p WHERE LOWER(p.nombre) LIKE LOWER(:nombre) AND p.disponible = true",
                Producto.class);
        query.setParameter("nombre", "%" + nombre + "%");
        return query.getResultList();
    }
}