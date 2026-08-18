-- ============================================================
-- SCRIPT DE BASE DE DATOS DEL PROYECTO COLORTINTES
-- GA6-220501096-AA2-EV03
-- Aprendiz: Kimberly Bustos
-- Programa: Análisis y Desarrollo de Software - Ficha 228118
-- SENA - Fase: Ejecución
-- ============================================================

-- Crear la base de datos
DROP DATABASE IF EXISTS colortintes_db;
CREATE DATABASE colortintes_db
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE colortintes_db;

-- ============================================================
-- TABLA: categoria
-- Almacena las categorías de productos de la tienda
-- ============================================================
CREATE TABLE categoria (
  id_categoria INT AUTO_INCREMENT PRIMARY KEY,
  nombre_categoria VARCHAR(80) NOT NULL UNIQUE,
  descripcion TEXT
) ENGINE=InnoDB;

-- ============================================================
-- TABLA: proveedor
-- Almacena la información de los proveedores
-- ============================================================
CREATE TABLE proveedor (
  id_proveedor INT AUTO_INCREMENT PRIMARY KEY,
  nombre_empresa VARCHAR(100) NOT NULL,
  contacto VARCHAR(80) NOT NULL,
  telefono VARCHAR(15) NOT NULL,
  email VARCHAR(100) UNIQUE,
  direccion VARCHAR(200)
) ENGINE=InnoDB;

-- ============================================================
-- TABLA: producto
-- Almacena el catálogo de tintes y productos capilares
-- ============================================================
CREATE TABLE producto (
  id_producto INT AUTO_INCREMENT PRIMARY KEY,
  nombre VARCHAR(100) NOT NULL,
  marca VARCHAR(60) NOT NULL,
  color VARCHAR(40),
  precio_unitario DECIMAL(10,2) NOT NULL,
  id_categoria INT NOT NULL,
  id_proveedor INT NOT NULL,
  CONSTRAINT fk_producto_categoria FOREIGN KEY (id_categoria)
    REFERENCES categoria(id_categoria)
    ON UPDATE CASCADE ON DELETE RESTRICT,
  CONSTRAINT fk_producto_proveedor FOREIGN KEY (id_proveedor)
    REFERENCES proveedor(id_proveedor)
    ON UPDATE CASCADE ON DELETE RESTRICT,
  CONSTRAINT chk_precio_producto CHECK (precio_unitario > 0)
) ENGINE=InnoDB;

-- ============================================================
-- TABLA: cliente
-- Almacena los datos de los clientes de la tienda
-- ============================================================
CREATE TABLE cliente (
  id_cliente INT AUTO_INCREMENT PRIMARY KEY,
  nombre VARCHAR(50) NOT NULL,
  apellido VARCHAR(50) NOT NULL,
  telefono VARCHAR(15) NOT NULL,
  email VARCHAR(100) UNIQUE,
  direccion VARCHAR(200),
  fecha_registro DATE NOT NULL DEFAULT (CURDATE())
) ENGINE=InnoDB;

-- ============================================================
-- TABLA: pedido
-- Registra los pedidos realizados por los clientes
-- ============================================================
CREATE TABLE pedido (
  id_pedido INT AUTO_INCREMENT PRIMARY KEY,
  id_cliente INT NOT NULL,
  fecha_pedido DATETIME NOT NULL DEFAULT NOW(),
  estado ENUM('pendiente','procesado','enviado','entregado','cancelado')
    NOT NULL DEFAULT 'pendiente',
  total DECIMAL(12,2) NOT NULL DEFAULT 0,
  CONSTRAINT fk_pedido_cliente FOREIGN KEY (id_cliente)
    REFERENCES cliente(id_cliente)
    ON UPDATE CASCADE ON DELETE RESTRICT
) ENGINE=InnoDB;

-- ============================================================
-- TABLA: detalle_pedido
-- Registra las líneas de detalle de cada pedido
-- ============================================================
CREATE TABLE detalle_pedido (
  id_detalle INT AUTO_INCREMENT PRIMARY KEY,
  id_pedido INT NOT NULL,
  id_producto INT NOT NULL,
  cantidad INT NOT NULL,
  precio_unitario DECIMAL(10,2) NOT NULL,
  subtotal DECIMAL(12,2) NOT NULL,
  CONSTRAINT fk_detalle_pedido FOREIGN KEY (id_pedido)
    REFERENCES pedido(id_pedido)
    ON UPDATE CASCADE ON DELETE CASCADE,
  CONSTRAINT fk_detalle_producto FOREIGN KEY (id_producto)
    REFERENCES producto(id_producto)
    ON UPDATE CASCADE ON DELETE RESTRICT,
  CONSTRAINT chk_cantidad CHECK (cantidad > 0),
  CONSTRAINT chk_precio_detalle CHECK (precio_unitario > 0)
) ENGINE=InnoDB;

-- ============================================================
-- TABLA: inventario
-- Control de existencias de cada producto
-- ============================================================
CREATE TABLE inventario (
  id_inventario INT AUTO_INCREMENT PRIMARY KEY,
  id_producto INT NOT NULL UNIQUE,
  cantidad_disponible INT NOT NULL DEFAULT 0,
  cantidad_minima INT NOT NULL DEFAULT 5,
  fecha_actualizacion DATETIME NOT NULL DEFAULT NOW(),
  CONSTRAINT fk_inventario_producto FOREIGN KEY (id_producto)
    REFERENCES producto(id_producto)
    ON UPDATE CASCADE ON DELETE CASCADE
) ENGINE=InnoDB;

-- ============================================================
-- TABLA: usuario
-- Gestión de usuarios del sistema
-- ============================================================
CREATE TABLE usuario (
  id_usuario INT AUTO_INCREMENT PRIMARY KEY,
  nombre_usuario VARCHAR(50) NOT NULL UNIQUE,
  contrasena VARCHAR(255) NOT NULL,
  rol ENUM('admin','vendedor','bodeguero') NOT NULL DEFAULT 'vendedor',
  estado ENUM('activo','inactivo') NOT NULL DEFAULT 'activo'
) ENGINE=InnoDB;

-- ============================================================
-- DATOS DE PRUEBA
-- ============================================================

-- Categorías
INSERT INTO categoria (nombre_categoria, descripcion) VALUES
  ('Tintes permanentes', 'Productos de coloración capilar de larga duración con amoniaco'),
  ('Tintes semipermanentes', 'Coloración temporal sin amoniaco ni peróxido'),
  ('Decolorantes', 'Productos para aclarar el tono natural del cabello'),
  ('Tratamientos capilares', 'Productos de cuidado y reparación post-coloración');

-- Proveedores
INSERT INTO proveedor (nombre_empresa, contacto, telefono, email, direccion) VALUES
  ('ColorMax S.A.S.', 'Laura García', '3001234567', 'ventas@colormax.com', 'Cra 15 #45-20, Cali, Valle del Cauca'),
  ('BellaTint Ltda.', 'Carlos Rodríguez', '3109876543', 'pedidos@bellatint.com', 'Calle 72 #10-50, Bogotá, Cundinamarca'),
  ('ProColor Internacional', 'Ana Martínez', '3205551234', 'info@procolor.com', 'Av. El Poblado #30-15, Medellín, Antioquia');

-- Productos
INSERT INTO producto (nombre, marca, color, precio_unitario, id_categoria, id_proveedor) VALUES
  ('Tinte Rubio Dorado', 'ColorMax', 'Rubio 7.3', 25000.00, 1, 1),
  ('Tinte Negro Natural', 'BellaTint', 'Negro 1.0', 22000.00, 1, 2),
  ('Tinte Castaño Claro', 'ProColor', 'Castaño 5.0', 24000.00, 1, 3),
  ('Tinte Rojo Intenso', 'ColorMax', 'Rojo 6.6', 28000.00, 1, 1),
  ('Semi Color Violeta', 'BellaTint', 'Violeta Fantasy', 19000.00, 2, 2),
  ('Decolorante Premium', 'ColorMax', NULL, 18000.00, 3, 1),
  ('Decolorante Suave', 'ProColor', NULL, 16000.00, 3, 3),
  ('Mascarilla Reparadora', 'BellaTint', NULL, 15000.00, 4, 2),
  ('Aceite de Argán Capilar', 'ProColor', NULL, 32000.00, 4, 3),
  ('Shampoo Post-Color', 'ColorMax', NULL, 12000.00, 4, 1);

-- Clientes
INSERT INTO cliente (nombre, apellido, telefono, email, direccion) VALUES
  ('María', 'López', '3001234567', 'maria.lopez@email.com', 'Cra 5 #10-20, Cali'),
  ('Juan', 'Pérez', '3109876543', 'juan.perez@email.com', 'Calle 45 #12-30, Cali'),
  ('Sofía', 'Ramírez', '3157654321', 'sofia.ramirez@email.com', 'Av 6N #25-10, Cali'),
  ('Andrés', 'Gómez', '3204567890', 'andres.gomez@email.com', 'Cra 100 #5-60, Cali');

-- Pedidos
INSERT INTO pedido (id_cliente, fecha_pedido, estado, total) VALUES
  (1, '2026-07-01 10:30:00', 'entregado', 68000.00),
  (2, '2026-07-05 14:15:00', 'procesado', 67000.00),
  (3, '2026-07-10 09:00:00', 'pendiente', 28000.00),
  (1, '2026-07-15 16:45:00', 'enviado', 44000.00);

-- Detalles de pedidos
INSERT INTO detalle_pedido (id_pedido, id_producto, cantidad, precio_unitario, subtotal) VALUES
  (1, 1, 2, 25000.00, 50000.00),
  (1, 6, 1, 18000.00, 18000.00),
  (2, 2, 1, 22000.00, 22000.00),
  (2, 8, 3, 15000.00, 45000.00),
  (3, 4, 1, 28000.00, 28000.00),
  (4, 7, 1, 16000.00, 16000.00),
  (4, 4, 1, 28000.00, 28000.00);

-- Inventario
INSERT INTO inventario (id_producto, cantidad_disponible, cantidad_minima) VALUES
  (1, 50, 10), (2, 35, 10), (3, 40, 10), (4, 25, 5),
  (5, 20, 5), (6, 60, 15), (7, 45, 15), (8, 30, 10),
  (9, 15, 5), (10, 55, 10);

-- Usuarios
INSERT INTO usuario (nombre_usuario, contrasena, rol, estado) VALUES
  ('admin_kimberly', SHA2('Admin2026*', 256), 'admin', 'activo'),
  ('vendedor01', SHA2('Vend2026*', 256), 'vendedor', 'activo'),
  ('bodeguero01', SHA2('Bodega2026*', 256), 'bodeguero', 'activo');

-- ============================================================
-- FIN DEL SCRIPT
-- ============================================================
SELECT 'Base de datos ColorTintes creada exitosamente.' AS resultado;
