# 🎨 ColorTintes - Sistema de Gestión de Tintes y Productos de Coloración Capilar

## Descripción
Sistema de información integral para la administración de una tienda especializada en tintes y productos de coloración capilar. Permite gestionar el catálogo de productos, clientes, pedidos, inventario y usuarios del sistema.

## Proyecto Formativo
- **Programa:** Análisis y Desarrollo de Software (ADSO)
- **Institución:** Servicio Nacional de Aprendizaje – SENA
- **Ficha:** 228118
- **Fase:** Ejecución
- **Autor:** Kimberly Bustos

## Tecnologías Utilizadas
- **Back-end:** Java 17, Servlets, Spring Boot 3.x
- **Front-end:** HTML5, CSS3, JavaScript
- **Base de datos:** MySQL 8.0, MongoDB
- **ORM/Acceso a datos:** JDBC, JPA
- **Control de versiones:** Git, GitHub
- **Testing:** JUnit 5, Postman
- **IDE:** IntelliJ IDEA / VS Code / Android Studio

## Estructura del Proyecto
```
colortintes-project/
├── src/main/java/com/colortintes/
│   ├── config/          → Configuración de conexión a BD
│   ├── modelo/          → Entidades del sistema
│   ├── dao/             → Acceso a datos (CRUD con JDBC)
│   ├── servlet/         → Servlets (GET/POST)
│   ├── auth/            → Servicio de autenticación
│   ├── controller/      → Controladores REST (Spring Boot)
│   └── service/         → Lógica de negocio
├── src/main/resources/  → Configuración Spring Boot
├── src/main/webapp/     → Vistas JSP
├── frontend/            → Interfaz web (HTML/CSS/JS)
├── database/            → Scripts SQL
└── docs/                → Documentación
```

## Módulos del Sistema
| Módulo | Descripción |
|--------|-------------|
| Productos | CRUD completo de tintes y productos capilares |
| Clientes | Registro y gestión de clientes |
| Pedidos | Procesamiento de pedidos con detalle |
| Inventario | Control de stock con alertas de mínimo |
| Usuarios | Autenticación y gestión de roles |

## Base de Datos
- **Motor:** MySQL 8.0
- **Nombre:** colortintes_db
- **Tablas:** 8 (categoria, proveedor, producto, cliente, pedido, detalle_pedido, inventario, usuario)
- **Script:** `database/colortintes_db.sql`

## API REST - Endpoints
| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | /api/productos | Listar productos |
| GET | /api/productos/{id} | Buscar por ID |
| POST | /api/productos | Crear producto |
| PUT | /api/productos/{id} | Actualizar producto |
| DELETE | /api/productos/{id} | Eliminar producto |
| POST | /api/auth/login | Iniciar sesión |
| POST | /api/auth/registro | Registrar usuario |

## Instalación y Ejecución
1. Clonar el repositorio: `git clone https://github.com/USUARIO/colortintes-project.git`
2. Importar la base de datos: `mysql -u root -p < database/colortintes_db.sql`
3. Configurar credenciales en `src/main/resources/application.properties`
4. Ejecutar con Maven: `mvn spring-boot:run`
5. Abrir el front-end: `frontend/index.html`

## Licencia
Proyecto académico – SENA 2026
