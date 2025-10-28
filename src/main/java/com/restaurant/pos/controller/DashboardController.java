package com.restaurant.pos.controller;

import com.restaurant.pos.model.*;
import com.restaurant.pos.service.*;
import org.zkoss.bind.annotation.*;
import org.zkoss.zk.ui.Component;
import org.zkoss.zk.ui.Executions;
import org.zkoss.zk.ui.select.SelectorComposer;
import org.zkoss.zk.ui.select.annotation.Wire;
import org.zkoss.zk.ui.select.annotation.Listen;
import org.zkoss.zk.ui.util.Clients;
import org.zkoss.zul.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import java.util.List;

@Controller
public class DashboardController extends SelectorComposer<Component> {

    @Autowired
    private MesaService mesaService;

    @Autowired
    private OrdenService ordenService;

    @Autowired
    private MeseroService meseroService;

    @Wire
    private Div contenedorMesas;

    private List<Mesa> mesas;
    private List<Mesero> meseros;
    private Mesero meseroSeleccionado;

    @Override
    public void doAfterCompose(Component comp) throws Exception {
        super.doAfterCompose(comp);
        cargarDatos();
        renderizarMesas();
    }

    private void cargarDatos() {
        mesas = mesaService.listarTodas();
        meseros = meseroService.listarActivos();

        // Si hay meseros, seleccionar el primero por defecto
        if (!meseros.isEmpty() && meseroSeleccionado == null) {
            meseroSeleccionado = meseros.get(0);
        }
    }

    private void renderizarMesas() {
        if (contenedorMesas == null) return;

        contenedorMesas.getChildren().clear();

        for (Mesa mesa : mesas) {
            Div cartaMesa = crearCartaMesa(mesa);
            contenedorMesas.appendChild(cartaMesa);
        }
    }

    private Div crearCartaMesa(Mesa mesa) {
        Div carta = new Div();
        carta.setSclass("mesa-card");
        carta.setStyle(String.format(
                "width: 150px; height: 120px; margin: 10px; padding: 15px; " +
                        "border: 2px solid %s; border-radius: 8px; " +
                        "background-color: %s; cursor: pointer; display: inline-block;",
                mesa.getEstadoColor(),
                mesa.getEstado() == EstadoMesa.DISPONIBLE ? "#f0f0f0" : "#ffe0e0"
        ));

        // Número de mesa
        Label lblNumero = new Label("Mesa " + mesa.getNumero());
        lblNumero.setStyle("font-size: 18px; font-weight: bold; display: block;");
        carta.appendChild(lblNumero);

        // Estado
        Label lblEstado = new Label(mesa.getEstadoTexto());
        lblEstado.setStyle("font-size: 12px; color: " + mesa.getEstadoColor() + "; display: block; margin-top: 5px;");
        carta.appendChild(lblEstado);

        // Capacidad
        Label lblCapacidad = new Label("Capacidad: " + mesa.getCapacidad());
        lblCapacidad.setStyle("font-size: 11px; display: block; margin-top: 5px;");
        carta.appendChild(lblCapacidad);

        // Mesero asignado
        if (mesa.getMesero() != null) {
            Label lblMesero = new Label(mesa.getMesero().getNombreCompleto());
            lblMesero.setStyle("font-size: 10px; display: block; margin-top: 5px; font-style: italic;");
            carta.appendChild(lblMesero);
        }

        // Evento click
        carta.addEventListener("onClick", event -> abrirMesa(mesa));

        return carta;
    }

    private void abrirMesa(Mesa mesa) {
        if (mesa.getEstado() == EstadoMesa.DISPONIBLE) {
            // Abrir ventana para tomar orden
            abrirVentanaOrden(mesa);
        } else if (mesa.getEstado() == EstadoMesa.OCUPADA) {
            // Ver orden actual
            Orden orden = ordenService.buscarOrdenActivaPorMesa(mesa);
            if (orden != null) {
                abrirVentanaOrdenExistente(orden);
            }
        }
    }

    private void abrirVentanaOrden(Mesa mesa) {
        Window ventana = (Window) Executions.createComponents(
                "/WEB-INF/zul/tomar-orden.zul", null, null);
        ventana.setAttribute("mesa", mesa);
        ventana.setAttribute("mesero", meseroSeleccionado);
        ventana.doModal();

        // Refrescar después de cerrar
        ventana.addEventListener("onClose", event -> {
            cargarDatos();
            renderizarMesas();
        });
    }

    private void abrirVentanaOrdenExistente(Orden orden) {
        Window ventana = (Window) Executions.createComponents(
                "/WEB-INF/zul/ver-orden.zul", null, null);
        ventana.setAttribute("orden", orden);
        ventana.doModal();

        // Refrescar después de cerrar
        ventana.addEventListener("onClose", event -> {
            cargarDatos();
            renderizarMesas();
        });
    }

    @Listen("onClick = #btnRefrescar")
    public void refrescar() {
        cargarDatos();
        renderizarMesas();
        Clients.showNotification("Actualizado", "info", null, "middle_center", 2000);
    }

    // Getters y Setters
    public List<Mesa> getMesas() {
        return mesas;
    }

    public List<Mesero> getMeseros() {
        return meseros;
    }

    public Mesero getMeseroSeleccionado() {
        return meseroSeleccionado;
    }

    public void setMeseroSeleccionado(Mesero meseroSeleccionado) {
        this.meseroSeleccionado = meseroSeleccionado;
    }
}