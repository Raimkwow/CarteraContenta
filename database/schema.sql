CREATE DATABASE IF NOT EXISTS carteracontenta
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE carteracontenta;

CREATE TABLE IF NOT EXISTS categoria (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(80) NOT NULL UNIQUE,
    tipo ENUM('GASTO', 'INGRESO') NOT NULL
);

CREATE TABLE IF NOT EXISTS gasto (
    id INT AUTO_INCREMENT PRIMARY KEY,
    concepto VARCHAR(120) NOT NULL,
    importe DECIMAL(10, 2) NOT NULL,
    fecha DATE NOT NULL,
    categoria_id INT NOT NULL,
    CONSTRAINT fk_gasto_categoria
        FOREIGN KEY (categoria_id) REFERENCES categoria(id)
        ON UPDATE CASCADE
        ON DELETE RESTRICT
);

CREATE TABLE IF NOT EXISTS ingreso (
    id INT AUTO_INCREMENT PRIMARY KEY,
    concepto VARCHAR(120) NOT NULL,
    importe DECIMAL(10, 2) NOT NULL,
    fecha DATE NOT NULL,
    categoria_id INT NOT NULL,
    CONSTRAINT fk_ingreso_categoria
        FOREIGN KEY (categoria_id) REFERENCES categoria(id)
        ON UPDATE CASCADE
        ON DELETE RESTRICT
);

INSERT INTO categoria (nombre, tipo) VALUES
    ('Alimentacion', 'GASTO'),
    ('Transporte', 'GASTO'),
    ('Ocio', 'GASTO'),
    ('Vivienda', 'GASTO'),
    ('Salario', 'INGRESO'),
    ('Regalo', 'INGRESO')
AS nueva_categoria
ON DUPLICATE KEY UPDATE
    nombre = nueva_categoria.nombre,
    tipo = nueva_categoria.tipo;
