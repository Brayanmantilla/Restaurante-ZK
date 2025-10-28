package com.restaurant.pos.controller;

import com.restaurant.pos.model.*;
import com.restaurant.pos.service.*;
import org.zkoss.bind.annotation.*;
import org.zkoss.zk.ui.Component;
import org.zkoss.zk.ui.Executions;
import org.zkoss.zk.ui.event.Event;
import org.zkoss.zk.ui.select.SelectorComposer;
import org.zkoss.zk.ui.select.annotation.Listen;
import org.zkoss.zk.ui.select.annotation.Wire;
import org.zkoss.zk.ui.util.Clients;
import org.zkoss.zul.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Controller
public class TomarOrdenController extends SelectorComposer<Component> {

    @Autowired
    private ProductoService productoService;

    @Autowired
    private CategoriaService categoriaService;

    @Autowired
    private OrdenService ordenService;

    @Wire
    private Window winTomarOrden;

    @Wire
    private Listbox lstCategorias;

    @Wire
    private Listbox lstProductos;

    @Wire
    private Listbox lstCarrito;

    @Wire
    private Label lblMesa;

    @Wire
    private Label lblTotal;

    private Mesa mesa;
    private Mesero mesero;
    private Orden orden;
    private List<Categoria> categorias;
    private List<Producto> productos;
    private List<ItemCarrito> carrito;
    private Categoria categoriaSeleccionada;

    @Override
    public void doAfterCompose(Component comp) throws Exception {
        super.doAfterCompose(comp);

        // Obtener datos de la ventana padre
        mesa = (Mesa) winTomarOrden.getAttribute("mesa");
        mesero = (Mesero) winTomarOrden.getAttribute("mesero");

        if (mesa == null || mesero == null) {
            Messagebox.show("Error: Datos incompletos", "Error", Messagebox.OK, Messagebox.ERROR);
            winTomarOrden.detach();
            return;
        }

        lblMesa.setValue("Mesa " + mesa.getNumero());

        // Crear orden
        orden = ordenService.crearOrden(mesa, mesero);
        carrito = new ArrayList<>();

        cargarCategorias();
    }

    private void cargarCategorias() {
        categorias = categoriaService.listarActivas();

        lstCategorias.getItems().clear();
        for (Categoria cat : categorias) {
            Listitem item = new Listitem();
            item.setLabel(cat.getNombre());
            item.setValue(cat);
            lstCategorias.appendChild(item);
        }

        if (!categorias.isEmpty()) {
            lstCategorias.setSelectedIndex(0);
            categoriaSeleccionada = categorias.get(0);
            cargarProductos();
        }
    }

    @Listen("onSelect = #lstCategorias")
    public void onSeleccionarCategoria() {
        Listitem item = lstCategorias.getSelectedItem();
        if (item != null) {
            categoriaSeleccionada = (Categoria) item.getValue();
            cargarProductos();
        }
    }

    private void cargarProductos() {
        if (categoriaSeleccionada == null) return;

        productos = productoService.buscarPorCategoria(categoriaSeleccionada);

        lstProductos.getItems().clear();
        for (Producto prod : productos) {
            Listitem item = new Listitem();

            Listcell cellNombre = new Listcell(prod.getNombre());
            Listcell cellPrecio = new Listcell(prod.getPrecioFormateado());
            Listcell cellAccion = new Listcell();

            Button btnAgregar = new Button("Agregar");
            btnAgregar.addEventListener("onClick", event -> agregarAlCarrito(prod));
            cellAccion.appendChild(btnAgregar);

            item.appendChild(cellNombre);
            item.appendChild(cellPrecio);
            item.appendChild(cellAccion);
            item.setValue(prod);

            lstProductos.appendChild(item);
        }
    }

    private void agregarAlCarrito(Producto producto) {
        // Buscar si ya existe en el carrito
        ItemCarrito existente = carrito.stream()
                .filter(i -> i.getProducto().getId().equals(producto.getId()))
                .findFirst()
                .orElse(null);

        if (existente != null) {
            existente.setCantidad(existente.getCantidad() + 1);
        } else {
            ItemCarrito nuevo = new ItemCarrito();
            nuevo.setProducto(producto);
            nuevo.setCantidad(1);
            nuevo.setNotas("");
            carrito.add(nuevo);
        }

        actualizarCarrito();
        Clients.showNotification("Producto agregado", "info", null, "top_right", 2000);
    }

    private void actualizarCarrito() {
        lstCarrito.getItems().clear();
        BigDecimal total = BigDecimal.ZERO;

        for (ItemCarrito item : carrito) {
            Listitem listitem = new Listitem();

            Listcell cellProducto = new Listcell(item.getProducto().getNombre());

            Listcell cellCantidad = new Listcell();
            Intbox intCantidad = new Intbox(item.getCantidad());
            intCantidad.setWidth("60px");
            intCantidad.addEventListener("onChange", event -> {
                item.setCantidad(intCantidad.getValue());
                actualizarCarrito();
            });
            cellCantidad.appendChild(intCantidad);

            Listcell cellPrecio = new Listcell(item.getProducto().getPrecioFormateado());

            BigDecimal subtotal = item.getProducto().getPrecio()
                    .multiply(new BigDecimal(item.getCantidad()));
            Listcell cellSubtotal = new Listcell("$" + subtotal.toString());

            Listcell cellAccion = new Listcell();
            Button btnEliminar = new Button("X");
            btnEliminar.setSclass("btn-danger");
            btnEliminar.addEventListener("onClick", event -> {
                carrito.remove(item);
                actualizarCarrito();
            });
            cellAccion.appendChild(btnEliminar);

            listitem.appendChild(cellProducto);
            listitem.appendChild(cellCantidad);
            listitem.appendChild(cellPrecio);
            listitem.appendChild(cellSubtotal);
            listitem.appendChild(cellAccion);

            lstCarrito.appendChild(listitem);

            total = total.add(subtotal);
        }

        lblTotal.setValue("Total: $" + total.toString());
    }

    @Listen("onClick = #btnGuardar")
    public void guardarOrden() {
        if (carrito.isEmpty()) {
            Messagebox.show("Debe agregar al menos un producto", "Advertencia",
                    Messagebox.OK, Messagebox.EXCLAMATION);
            return;
        }

        try {
            for (ItemCarrito item : carrito) {
                ordenService.agregarProducto(
                        orden.getId(),
                        item.getProducto(),
                        item.getCantidad(),
                        item.getNotas()
                );
            }

            Messagebox.show("Orden guardada exitosamente", "Éxito",
                    Messagebox.OK, Messagebox.INFORMATION);
            winTomarOrden.detach();

        } catch (Exception e) {
            Messagebox.show("Error al guardar: " + e.getMessage(), "Error",
                    Messagebox.OK, Messagebox.ERROR);
        }
    }

    @Listen("onClick = #btnCancelar")
    public void cancelar() {
        winTomarOrden.detach();
    }

    // Clase auxiliar para el carrito
    public static class ItemCarrito {
        private Producto producto;
        private Integer cantidad;
        private String notas;

        public Producto getProducto() { return producto; }
        public void setProducto(Producto producto) { this.producto = producto; }
        public Integer getCantidad() { return cantidad; }
        public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }
        public String getNotas() { return notas; }
        public void setNotas(String notas) { this.notas = notas; }
    }
}