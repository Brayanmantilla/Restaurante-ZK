package com.restaurant.pos.model;

public enum EstadoDetalle {
    PENDIENTE("Pendiente"),
    EN_COCINA("En Cocina"),
    LISTO("Listo"),
    SERVIDO("Servido");

    private final String descripcion;

    EstadoDetalle(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}