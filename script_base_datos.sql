
-- Crear base de datos
CREATE DATABASE IF NOT EXISTS universidad;
USE universidad;

-- Crear tabla Funcionario
CREATE TABLE Funcionario (
    id_funcionario INT AUTO_INCREMENT PRIMARY KEY,
    tipo_id VARCHAR(5),
    numero_id VARCHAR(20) UNIQUE,
    nombres VARCHAR(100),
    apellidos VARCHAR(100),
    estado_civil VARCHAR(20),
    sexo CHAR(1),
    direccion VARCHAR(150),
    telefono VARCHAR(20),
    fecha_nacimiento DATE
);

-- Crear tabla GrupoFamiliar
CREATE TABLE GrupoFamiliar (
    id_familiar INT AUTO_INCREMENT PRIMARY KEY,
    id_funcionario INT,
    nombre VARCHAR(100),
    parentesco VARCHAR(50),
    fecha_nacimiento DATE,
    FOREIGN KEY (id_funcionario) REFERENCES Funcionario(id_funcionario) ON DELETE CASCADE
);

-- Crear tabla Estudio
CREATE TABLE Estudio (
    id_estudio INT AUTO_INCREMENT PRIMARY KEY,
    id_funcionario INT,
    universidad VARCHAR(100),
    nivel VARCHAR(50),
    titulo VARCHAR(100),
    FOREIGN KEY (id_funcionario) REFERENCES Funcionario(id_funcionario) ON DELETE CASCADE
);

-- Insertar datos iniciales
INSERT INTO Funcionario (tipo_id, numero_id, nombres, apellidos, estado_civil, sexo, direccion, telefono, fecha_nacimiento)
VALUES ('CC', '1001234567', 'Ana', 'Ramírez', 'Soltera', 'F', 'Calle 10 #20-30', '3001234567', '1990-01-15');

INSERT INTO GrupoFamiliar (id_funcionario, nombre, parentesco, fecha_nacimiento)
VALUES (1, 'Laura Ramírez', 'Hija', '2010-05-20');

INSERT INTO Estudio (id_funcionario, universidad, nivel, titulo)
VALUES (1, 'Universidad de Antioquia', 'Pregrado', 'Ingeniería de Sistemas');
