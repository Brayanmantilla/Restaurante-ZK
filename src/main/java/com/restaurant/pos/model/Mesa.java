package com.restaurant.pos.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import javax.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "mesas")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Mesa implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private Integer numero;

    @Column(nullable = false)
    private Integer capacidad;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoMesa estado;

    @ManyToOne
    @JoinColumn(name = "mesero_id")
    private Mesero mesero;

    @Column(name = "posicion_x")
    private Integer posicionX;

    @Column(name = "posicion_y")
    private Integer posicionY;

    public String getEstadoColor() {
        switch (estado) {
            case DISPONIBLE:
                return "#4CAF50"; // Verde
            case OCUPADA:
                return "#F44336"; // Rojo
            case RESERVADA:
                return "#FF9800"; // Naranja
            default:
                return "#9E9E9E"; // Gris
        }
    }

    public String getEstadoTexto() {
        return estado.name();
    }
}