package com.restaurant.pos.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import javax.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "meseros")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Mesero implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private String apellido;

    @Column(unique = true)
    private String codigo;

    @Column(nullable = false)
    private Boolean activo = true;

    public String getNombreCompleto() {
        return nombre + " " + apellido;
    }
}