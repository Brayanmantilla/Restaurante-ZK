package com.restaurant.pos.repository;

import com.restaurant.pos.model.EstadoOrden;
import com.restaurant.pos.model.Mesa;
import com.restaurant.pos.model.Orden;
import org.springframework.stereotype.Repository;
import javax.persistence.TypedQuery;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public class OrdenRepository extends GenericRepository<Orden, Long> {

    public OrdenRepository() {
        super(Orden.class);
    }

    @Override
    protected Long getEntityId(Orden entity) {
        return entity.getId();
    }

    public Orden findOrdenActivaByMesa(Mesa mesa) {
        TypedQuery<Orden> query = entityManager.createQuery(
                "SELECT o FROM Orden o WHERE o.mesa = :mesa AND o.estado NOT IN (:estadosFinales)",
                Orden.class);
        query.setParameter("mesa", mesa);
        query.setParameter("estadosFinales", List.of(EstadoOrden.PAGADA, EstadoOrden.CANCELADA));
        List<Orden> results = query.getResultList();
        return results.isEmpty() ? null : results.get(0);
    }

    public List<Orden> findByEstado(EstadoOrden estado) {
        TypedQuery<Orden> query = entityManager.createQuery(
                "SELECT o FROM Orden o WHERE o.estado = :estado ORDER BY o.fechaHora DESC",
                Orden.class);
        query.setParameter("estado", estado);
        return query.getResultList();
    }

    public List<Orden> findOrdenesDelDia() {
        LocalDateTime inicioDia = LocalDateTime.now().withHour(0).withMinute(0).withSecond(0);
        LocalDateTime finDia = LocalDateTime.now().withHour(23).withMinute(59).withSecond(59);

        TypedQuery<Orden> query = entityManager.createQuery(
                "SELECT o FROM Orden o WHERE o.fechaHora BETWEEN :inicio AND :fin ORDER BY o.fechaHora DESC",
                Orden.class);
        query.setParameter("inicio", inicioDia);
        query.setParameter("fin", finDia);
        return query.getResultList();
    }

    public String generarNumeroOrden() {
        TypedQuery<Long> query = entityManager.createQuery(
                "SELECT COUNT(o) FROM Orden o WHERE DATE(o.fechaHora) = CURRENT_DATE", Long.class);
        Long count = query.getSingleResult();
        return String.format("ORD-%s-%04d",
                LocalDateTime.now().toLocalDate().toString().replace("-", ""),
                count + 1);
    }
}