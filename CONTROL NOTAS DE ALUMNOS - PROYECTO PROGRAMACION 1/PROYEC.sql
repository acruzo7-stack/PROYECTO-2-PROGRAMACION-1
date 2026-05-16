
CREATE DATABASE IF NOT EXISTS control_notas;


USE control_notas;


CREATE TABLE IF NOT EXISTS alumnos (
    id INT PRIMARY KEY AUTO_INCREMENT,
    carnet VARCHAR(20) NOT NULL UNIQUE,
    nombres VARCHAR(100) NOT NULL,
    apellidos VARCHAR(100) NOT NULL,
    seccion CHAR(1) NOT NULL,
    nota DECIMAL(5,2) DEFAULT NULL
);

REPLACE INTO alumnos (carnet, nombres, apellidos, seccion, nota)
VALUES ('7690255303', 'Abner', 'Elias', 'A', NULL);