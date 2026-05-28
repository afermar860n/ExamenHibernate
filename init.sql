CREATE DATABASE IF NOT EXISTS tienda;
USE tienda;

DROP TABLE IF EXISTS pedidos;
DROP TABLE IF EXISTS productos;
DROP TABLE IF EXISTS clientes;

CREATE TABLE clientes (
    id_cliente INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    direccion VARCHAR(150),
    telefono VARCHAR(20),
    correo VARCHAR(100),
    ciudad VARCHAR(100)
);

CREATE TABLE productos (
    id_producto INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    precio DECIMAL(10,2) NOT NULL,
    stock INT NOT NULL
);

CREATE TABLE pedidos (
    id_pedido INT AUTO_INCREMENT PRIMARY KEY,
    fecha DATE NOT NULL,
    id_cliente INT NOT NULL,
    id_producto INT NOT NULL,
    cantidad INT NOT NULL,
    estado VARCHAR(50) NOT NULL,
    CONSTRAINT fk_pedidos_clientes
        FOREIGN KEY (id_cliente) REFERENCES clientes(id_cliente),
    CONSTRAINT fk_pedidos_productos
        FOREIGN KEY (id_producto) REFERENCES productos(id_producto)
);

INSERT INTO clientes (nombre, direccion, telefono, correo, ciudad) VALUES
    ('Juan Perez', 'Calle Luna 1', '600000001', 'juan@email.com', 'Madrid'),
    ('Ana Lopez', 'Calle Sol 2', '600000002', 'ana@email.com', 'Sevilla'),
    ('Luis Garcia', 'Calle Mar 3', '600000003', 'luis@email.com', 'Cadiz');

INSERT INTO productos (nombre, precio, stock) VALUES
    ('Teclado', 20.00, 50),
    ('Raton', 10.00, 80),
    ('Monitor', 120.00, 20),
    ('Impresora', 90.00, 15);

INSERT INTO pedidos (fecha, id_cliente, id_producto, cantidad, estado) VALUES
    ('2025-01-10', 1, 1, 2, 'Enviado'),
    ('2025-01-11', 1, 2, 1, 'Pendiente'),
    ('2025-01-12', 2, 3, 1, 'Entregado'),
    ('2025-01-13', 3, 4, 2, 'Cancelado'),
    ('2025-01-14', 2, 1, 3, 'Enviado');