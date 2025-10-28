# 🍽️ Restaurant POS System - ZK Framework

Sistema de Punto de Venta (POS) completo para restaurantes desarrollado con **ZK Framework**, **Spring** y **JPA/Hibernate**.

## 📋 Características Principales

### 1. Dashboard de Mesas 🏠
- Vista visual de todas las mesas del restaurante
- Estados de mesas (Disponible, Ocupada, Reservada, En Limpieza)
- Código de colores intuitivo
- Información de capacidad y mesero asignado
- Click en mesa para abrir/ver orden

### 2. Gestión de Órdenes 📝
- Toma de pedidos con interfaz intuitiva
- Navegación por categorías
- Carrito de compra en tiempo real
- Cálculo automático de totales
- Notas especiales por platillo
- Control de cantidades

### 3. Gestión de Productos 🍕
- Productos organizados por categorías
- Información de precios y disponibilidad
- Tiempo de preparación estimado
- Búsqueda rápida de productos

### 4. Gestión de Meseros 👨‍🍳
- Registro de meseros
- Asignación de mesas
- Seguimiento de órdenes por mesero

### 5. Sistema de Pagos 💰
- Múltiples métodos de pago
- Cálculo automático de impuestos
- Sistema de propinas
- Generación de tickets

## 🛠️ Tecnologías Utilizadas

- **ZK Framework 9.6.4** - UI Framework
- **Spring Framework 5.3.27** - Backend Framework
- **JPA/Hibernate 5.6.15** - ORM
- **H2 Database** - Base de datos en memoria (desarrollo)
- **MySQL** - Soporte para producción (opcional)
- **Maven** - Gestión de dependencias
- **Lombok** - Reducción de código boilerplate

## 📦 Estructura del Proyecto

```
restaurant-pos-zk/
├── src/
│   ├── main/
│   │   ├── java/com/restaurant/pos/
│   │   │   ├── config/          # Configuración e inicialización
│   │   │   ├── controller/      # Controladores ZK
│   │   │   ├── model/           # Entidades JPA
│   │   │   ├── repository/      # Repositorios de datos
│   │   │   └── service/         # Lógica de negocio
│   │   ├── resources/           # Recursos de la aplicación
│   │   └── webapp/
│   │       └── WEB-INF/
│   │           ├── zul/         # Páginas ZK (interfaz de usuario)
│   │           ├── applicationContext.xml
│   │           ├── web.xml
│   │           └── zk.xml
│   └── test/                    # Tests unitarios
└── pom.xml                      # Configuración Maven
```

## 🚀 Instalación y Ejecución

### Prerrequisitos
- Java JDK 11 o superior
- Maven 3.6 o superior
- IDE (Eclipse, IntelliJ IDEA, NetBeans)
- Servidor de aplicaciones (Tomcat 9+, Jetty, etc.)

### Pasos de Instalación

1. **Clonar o descargar el proyecto**
   ```bash
   cd restaurant-pos-zk
   ```

2. **Compilar el proyecto**
   ```bash
   mvn clean install
   ```

3. **Ejecutar con Maven (Jetty)**
   ```bash
   mvn jetty:run
   ```
   O usar el plugin de Tomcat:
   ```bash
   mvn tomcat7:run
   ```

4. **Desplegar en servidor**
    - Copiar el archivo `restaurant-pos.war` del directorio `target/` a la carpeta `webapps` de Tomcat
    - O importar el proyecto en tu IDE y ejecutarlo desde ahí

5. **Acceder a la aplicación**
   ```
   http://localhost:8080/restaurant-pos/WEB-INF/zul/index.zul
   ```

## 💾 Configuración de Base de Datos

### Desarrollo (H2 - por defecto)
El proyecto viene configurado con H2 en memoria, perfecto para desarrollo y pruebas.

### Producción (MySQL)
Para usar MySQL en producción:

1. Crear la base de datos:
   ```sql
   CREATE DATABASE restaurant_pos CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
   ```

2. Modificar `applicationContext.xml`:
    - Comentar el bean de H2
    - Descomentar y configurar el bean de MySQL con tus credenciales

3. Descomentar la dependencia de MySQL en `pom.xml`

## 📊 Datos de Prueba

El sistema incluye datos de prueba que se cargan automáticamente:

### Meseros
- Juan Pérez (M001)
- María García (M002)
- Carlos Rodríguez (M003)

### Mesas
- 20 mesas con diferentes capacidades
- Todas inician en estado "Disponible"

### Productos
- **Entradas**: Ensalada César, Nachos con Queso, Alitas Buffalo
- **Platos Fuertes**: Filete de Res, Salmón, Pasta Alfredo, Hamburguesa
- **Bebidas**: Coca-Cola, Agua Natural, Limonada
- **Postres**: Pastel de Chocolate, Helado, Tiramisú

## 🎯 Flujo de Uso

1. **Seleccionar Mesero**: En el dashboard, seleccionar el mesero activo
2. **Click en Mesa Disponible**: Abrir ventana de toma de orden
3. **Seleccionar Categoría**: Navegar por las categorías de productos
4. **Agregar Productos**: Click en "Agregar" para añadir al carrito
5. **Ajustar Cantidades**: Modificar cantidades directamente en el carrito
6. **Guardar Orden**: Confirmar la orden (la mesa cambia a "Ocupada")
7. **Ver Orden Activa**: Click en mesa ocupada para ver/modificar orden
8. **Procesar Pago**: Finalizar orden y liberar mesa

## 🔧 Características Técnicas

### Arquitectura
- **Patrón MVC** con ZK Framework
- **Inyección de Dependencias** con Spring
- **Transacciones** gestionadas por Spring
- **Persistencia** con JPA/Hibernate

### Componentes ZK Utilizados
- `Window` - Ventanas modales
- `Borderlayout` - Diseño principal
- `Listbox` - Listas de datos
- `Grid` - Tablas de información
- `Div` - Contenedores personalizados
- `Hbox/Vbox` - Layouts horizontales/verticales

### Características de Diseño
- Diseño responsive
- Código de colores intuitivo
- Actualizaciones en tiempo real
- Notificaciones al usuario
- Validaciones de datos

## 📱 Funcionalidades Futuras

- [ ] Dashboard de Cocina (Kitchen Display System)
- [ ] Reportes y Analytics
- [ ] Sistema de Reservaciones
- [ ] Gestión de Inventario
- [ ] Integración con Impresoras de Tickets
- [ ] Panel de Administración
- [ ] Facturación Electrónica
- [ ] Multi-sucursal
- [ ] App Móvil para Meseros

## 🐛 Solución de Problemas

### Error: No se carga la página
- Verificar que el puerto 8080 esté disponible
- Revisar logs del servidor para errores de configuración

### Error: Base de datos
- Verificar configuración en `applicationContext.xml`
- Para MySQL, asegurar que el servicio esté corriendo

### Error: Dependencias de Maven
```bash
mvn clean install -U
```

## 📝 Licencia

Este proyecto es un ejemplo educativo y está disponible para uso libre.

## 👨‍💻 Autor

Desarrollado con ❤️ usando ZK Framework

## 🤝 Contribuciones

Las contribuciones son bienvenidas. Por favor:
1. Fork el proyecto
2. Crea tu feature branch
3. Commit tus cambios
4. Push al branch
5. Abre un Pull Request

## 📞 Soporte

Para preguntas o problemas:
- Revisa la documentación de ZK: https://www.zkoss.org/documentation
- Consulta la documentación de Spring: https://spring.io/docs

---

**¡Disfruta desarrollando con ZK Framework!** 🚀