-- Base de datos para el ejercicio RenfeCercanias.
-- Ejecuta este script desde MySQL Workbench o la consola de MySQL.

CREATE DATABASE IF NOT EXISTS renfe_cercanias
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE renfe_cercanias;

DROP TABLE IF EXISTS trenes;

CREATE TABLE trenes (
    id INT AUTO_INCREMENT PRIMARY KEY,
    hora_salida VARCHAR(10) NOT NULL,
    origen VARCHAR(100) NOT NULL,
    hora_llegada VARCHAR(10) NOT NULL,
    destino VARCHAR(100) NOT NULL
);

INSERT INTO trenes (hora_salida, origen, hora_llegada, destino) VALUES
('08:15', 'Madrid Atocha', '08:32', 'Vallecas'),
('08:30', 'Madrid Chamartín', '09:05', 'Alcalá de Henares'),
('08:45', 'Madrid Atocha', '09:10', 'Aranjuez'),
('09:00', 'Príncipe Pío', '09:28', 'Móstoles-El Soto'),
('09:15', 'Madrid Chamartín', '09:47', 'Guadalajara'),
('09:30', 'Madrid Atocha', '10:02', 'Cercedilla'),
('09:45', 'Nuevos Ministerios', '10:08', 'Alcobendas-S.S. Reyes'),
('10:00', 'Madrid Atocha', '10:36', 'Parla');
