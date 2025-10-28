package com.restaurant.pos.config;

import com.restaurant.pos.model.*;
import com.restaurant.pos.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import javax.annotation.PostConstruct;
import java.math.BigDecimal;

@Component
public class DataInitializer {

    @Autowired
    private MesaService mesaService;

    @Autowired
    private MeseroService meseroService;

    @Autowired
    private CategoriaService categoriaService;

    @Autowired
    private ProductoService productoService;

    @PostConstruct
    public void init() {
        System.out.println("Inicializando datos de prueba...");

        // Crear meseros
        Mesero mesero1 = new Mesero();
        mesero1.setNombre("Juan");
        mesero1.setApellido("Pérez");
        mesero1.setCodigo("M001");
        mesero1.setActivo(true);
        meseroService.guardar(mesero1);

        Mesero mesero2 = new Mesero();
        mesero2.setNombre("María");
        mesero2.setApellido("García");
        mesero2.setCodigo("M002");
        mesero2.setActivo(true);
        meseroService.guardar(mesero2);

        Mesero mesero3 = new Mesero();
        mesero3.setNombre("Carlos");
        mesero3.setApellido("Rodríguez");
        mesero3.setCodigo("M003");
        mesero3.setActivo(true);
        meseroService.guardar(mesero3);

        // Crear mesas
        for (int i = 1; i <= 20; i++) {
            Mesa mesa = new Mesa();
            mesa.setNumero(i);
            mesa.setCapacidad(i % 3 == 0 ? 6 : (i % 2 == 0 ? 4 : 2));
            mesa.setEstado(EstadoMesa.DISPONIBLE);
            mesa.setPosicionX(((i - 1) % 5) * 100);
            mesa.setPosicionY(((i - 1) / 5) * 100);
            mesaService.guardar(mesa);
        }

        // Crear categorías
        Categoria catEntradas = new Categoria();
        catEntradas.setNombre("Entradas");
        catEntradas.setDescripcion("Platillos de entrada");
        catEntradas.setIcono("🥗");
        catEntradas.setActivo(true);
        categoriaService.guardar(catEntradas);

        Categoria catPlatosFuertes = new Categoria();
        catPlatosFuertes.setNombre("Platos Fuertes");
        catPlatosFuertes.setDescripcion("Platos principales");
        catPlatosFuertes.setIcono("🍖");
        catPlatosFuertes.setActivo(true);
        categoriaService.guardar(catPlatosFuertes);

        Categoria catBebidas = new Categoria();
        catBebidas.setNombre("Bebidas");
        catBebidas.setDescripcion("Bebidas y refrescos");
        catBebidas.setIcono("🥤");
        catBebidas.setActivo(true);
        categoriaService.guardar(catBebidas);

        Categoria catPostres = new Categoria();
        catPostres.setNombre("Postres");
        catPostres.setDescripcion("Postres y dulces");
        catPostres.setIcono("🍰");
        catPostres.setActivo(true);
        categoriaService.guardar(catPostres);

        // Crear productos - Entradas
        Producto prod1 = new Producto();
        prod1.setNombre("Ensalada César");
        prod1.setDescripcion("Lechuga romana, crutones, queso parmesano");
        prod1.setPrecio(new BigDecimal("8.50"));
        prod1.setCategoria(catEntradas);
        prod1.setDisponible(true);
        prod1.setTiempoPreparacion(10);
        productoService.guardar(prod1);

        Producto prod2 = new Producto();
        prod2.setNombre("Nachos con Queso");
        prod2.setDescripcion("Chips de tortilla con queso cheddar fundido");
        prod2.setPrecio(new BigDecimal("7.99"));
        prod2.setCategoria(catEntradas);
        prod2.setDisponible(true);
        prod2.setTiempoPreparacion(8);
        productoService.guardar(prod2);

        Producto prod3 = new Producto();
        prod3.setNombre("Alitas Buffalo");
        prod3.setDescripcion("Alitas de pollo con salsa picante");
        prod3.setPrecio(new BigDecimal("10.99"));
        prod3.setCategoria(catEntradas);
        prod3.setDisponible(true);
        prod3.setTiempoPreparacion(15);
        productoService.guardar(prod3);

        // Crear productos - Platos Fuertes
        Producto prod4 = new Producto();
        prod4.setNombre("Filete de Res");
        prod4.setDescripcion("Filete de res con papas y vegetales");
        prod4.setPrecio(new BigDecimal("22.99"));
        prod4.setCategoria(catPlatosFuertes);
        prod4.setDisponible(true);
        prod4.setTiempoPreparacion(25);
        productoService.guardar(prod4);

        Producto prod5 = new Producto();
        prod5.setNombre("Salmón a la Parrilla");
        prod5.setDescripcion("Salmón fresco con arroz y espárragos");
        prod5.setPrecio(new BigDecimal("18.99"));
        prod5.setCategoria(catPlatosFuertes);
        prod5.setDisponible(true);
        prod5.setTiempoPreparacion(20);
        productoService.guardar(prod5);

        Producto prod6 = new Producto();
        prod6.setNombre("Pasta Alfredo");
        prod6.setDescripcion("Fettuccine en salsa alfredo con pollo");
        prod6.setPrecio(new BigDecimal("15.99"));
        prod6.setCategoria(catPlatosFuertes);
        prod6.setDisponible(true);
        prod6.setTiempoPreparacion(18);
        productoService.guardar(prod6);

        Producto prod7 = new Producto();
        prod7.setNombre("Hamburguesa Clásica");
        prod7.setDescripcion("Hamburguesa de res con queso, lechuga y tomate");
        prod7.setPrecio(new BigDecimal("12.99"));
        prod7.setCategoria(catPlatosFuertes);
        prod7.setDisponible(true);
        prod7.setTiempoPreparacion(15);
        productoService.guardar(prod7);

        // Crear productos - Bebidas
        Producto prod8 = new Producto();
        prod8.setNombre("Coca-Cola");
        prod8.setDescripcion("Refresco de cola 355ml");
        prod8.setPrecio(new BigDecimal("2.50"));
        prod8.setCategoria(catBebidas);
        prod8.setDisponible(true);
        prod8.setTiempoPreparacion(2);
        productoService.guardar(prod8);

        Producto prod9 = new Producto();
        prod9.setNombre("Agua Natural");
        prod9.setDescripcion("Agua purificada 500ml");
        prod9.setPrecio(new BigDecimal("1.50"));
        prod9.setCategoria(catBebidas);
        prod9.setDisponible(true);
        prod9.setTiempoPreparacion(1);
        productoService.guardar(prod9);

        Producto prod10 = new Producto();
        prod10.setNombre("Limonada Natural");
        prod10.setDescripcion("Limonada fresca con hielo");
        prod10.setPrecio(new BigDecimal("3.50"));
        prod10.setCategoria(catBebidas);
        prod10.setDisponible(true);
        prod10.setTiempoPreparacion(5);
        productoService.guardar(prod10);

        // Crear productos - Postres
        Producto prod11 = new Producto();
        prod11.setNombre("Pastel de Chocolate");
        prod11.setDescripcion("Delicioso pastel de chocolate con crema");
        prod11.setPrecio(new BigDecimal("6.99"));
        prod11.setCategoria(catPostres);
        prod11.setDisponible(true);
        prod11.setTiempoPreparacion(5);
        productoService.guardar(prod11);

        Producto prod12 = new Producto();
        prod12.setNombre("Helado de Vainilla");
        prod12.setDescripcion("3 bolas de helado con topping");
        prod12.setPrecio(new BigDecimal("5.50"));
        prod12.setCategoria(catPostres);
        prod12.setDisponible(true);
        prod12.setTiempoPreparacion(3);
        productoService.guardar(prod12);

        Producto prod13 = new Producto();
        prod13.setNombre("Tiramisú");
        prod13.setDescripcion("Postre italiano con café y mascarpone");
        prod13.setPrecio(new BigDecimal("7.99"));
        prod13.setCategoria(catPostres);
        prod13.setDisponible(true);
        prod13.setTiempoPreparacion(5);
        productoService.guardar(prod13);

        System.out.println("✅ Datos de prueba inicializados correctamente!");
        System.out.println("📊 20 Mesas creadas");
        System.out.println("👥 3 Meseros creados");
        System.out.println("📂 4 Categorías creadas");
        System.out.println("🍽️ 13 Productos creados");
    }
}