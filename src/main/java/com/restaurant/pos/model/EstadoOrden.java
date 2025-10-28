package com.restaurant.pos.model;

public enum EstadoOrden {
    PENDIENTE("Pendiente"),
    EN_PREPARACION("En Preparación"),
    LISTA("Lista"),
    SERVIDA("Servida"),
    PAGADA("Pagada"),
    CANCELADA("Cancelada");

    private final String descripcion;

    EstadoOrden(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getColor() {
        switch (this) {
            case PENDIENTE:
                return "#FF9800"; // Naranja
            case EN_PREPARACION:
                return "#2196F3"; // Azul
            case LISTA:
                return "#4CAF50"; // Verde
            case SERVIDA:
                return "#009688"; // Teal
            case PAGADA:
                return "#795548"; // Marrón
            case CANCELADA:
                return "#F44336"; // Rojo
            default:
                return "#9E9E9E"; // Gris
        }
    }
}