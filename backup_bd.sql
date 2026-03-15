CREATE DATABASE IF NOT EXISTS aa2_backend CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE aa2_backend;

DROP TABLE IF EXISTS productos;
DROP TABLE IF EXISTS categorias;
DROP TABLE IF EXISTS usuarios;

CREATE TABLE usuarios (
  id BIGINT NOT NULL AUTO_INCREMENT,
  nombre VARCHAR(100) NOT NULL,
  username VARCHAR(50) NOT NULL UNIQUE,
  correo VARCHAR(120) NOT NULL UNIQUE,
  password VARCHAR(255) NOT NULL,
  rol VARCHAR(30) NOT NULL,
  activo TINYINT(1) NOT NULL DEFAULT 1,
  PRIMARY KEY (id)
);

CREATE TABLE categorias (
  id BIGINT NOT NULL AUTO_INCREMENT,
  nombre VARCHAR(100) NOT NULL UNIQUE,
  descripcion VARCHAR(255),
  activo TINYINT(1) NOT NULL DEFAULT 1,
  PRIMARY KEY (id)
);

CREATE TABLE productos (
  id BIGINT NOT NULL AUTO_INCREMENT,
  nombre VARCHAR(120) NOT NULL,
  descripcion VARCHAR(255),
  precio DECIMAL(10,2) NOT NULL,
  stock INT NOT NULL,
  imagen_url VARCHAR(255),
  activo TINYINT(1) NOT NULL DEFAULT 1,
  categoria_id BIGINT NOT NULL,
  PRIMARY KEY (id),
  CONSTRAINT fk_productos_categoria
    FOREIGN KEY (categoria_id) REFERENCES categorias(id)
    ON UPDATE CASCADE
    ON DELETE RESTRICT
);

INSERT INTO usuarios (nombre, username, correo, password, rol, activo) VALUES
('Administrador General', 'admin', 'admin@universidad.com', '$2a$10$7QW6f7n0i8hCuv7m3t3LQ.HCj4vVgL9eV5mYpQ0j0cQd6vGv4nN8W', 'ADMIN', 1);

INSERT INTO categorias (nombre, descripcion, activo) VALUES
('Laptops', 'Equipos portátiles de uso personal y profesional', 1),
('Celulares', 'Dispositivos móviles inteligentes', 1),
('Accesorios', 'Accesorios tecnológicos para equipos', 1);

INSERT INTO productos (nombre, descripcion, precio, stock, imagen_url, activo, categoria_id) VALUES
('Laptop Lenovo IdeaPad', 'Laptop de 16 GB RAM y 512 SSD', 3200000.00, 8, 'https://example.com/laptop-lenovo.jpg', 1, 1),
('iPhone 14', 'Celular de alto rendimiento y excelente cámara', 4100000.00, 5, 'https://example.com/iphone14.jpg', 1, 2),
('Mouse Inalámbrico Logitech', 'Mouse ergonómico inalámbrico', 95000.00, 25, 'https://example.com/mouse-logitech.jpg', 1, 3);
