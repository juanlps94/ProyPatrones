CREATE DATABASE sistema_investigacion;
USE sistema_investigacion;

CREATE TABLE usuario (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    correo VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(100) NOT NULL,
    rol ENUM('ADMIN', 'INVESTIGADOR') NOT NULL
);

CREATE TABLE caso (
    id INT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(200) NOT NULL,
    descripcion TEXT,
    fecha_creacion DATETIME DEFAULT CURRENT_TIMESTAMP,
    estado ENUM('ABIERTO', 'ASIGNADO', 'CERRADO') NOT NULL,
    investigador_id INT,
    FOREIGN KEY (investigador_id) REFERENCES usuario(id)
);

CREATE TABLE seguimiento (
    id INT AUTO_INCREMENT PRIMARY KEY,
    caso_id INT NOT NULL,
    observacion TEXT NOT NULL,
    fecha DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (caso_id) REFERENCES caso(id)
);

CREATE TABLE auditoria (
    id INT AUTO_INCREMENT PRIMARY KEY,
    usuario_id INT,
    accion VARCHAR(200),
    fecha DATETIME DEFAULT CURRENT_TIMESTAMP
);
