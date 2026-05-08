-- =============================================
-- Base de datos: Authors
-- Proyecto: Directorio de Autores - UDB
-- Persona 1: Base de datos
-- =============================================

CREATE DATABASE IF NOT EXISTS Authors CHARACTER SET utf8 COLLATE utf8_general_ci;
USE Authors;

-- Tabla de géneros literarios
CREATE TABLE IF NOT EXISTS literarygenre (
    id_genre    INT AUTO_INCREMENT PRIMARY KEY,
    genre_name  VARCHAR(100) NOT NULL
);

-- Tabla de autores
CREATE TABLE IF NOT EXISTS author (
    id_author   INT AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(150) NOT NULL,
    birthdate   DATE         NOT NULL,
    phone       VARCHAR(20)  NOT NULL,
    id_genre    INT          NOT NULL,
    CONSTRAINT fk_author_genre FOREIGN KEY (id_genre) REFERENCES literarygenre(id_genre)
);

-- Datos iniciales de géneros
INSERT INTO literarygenre (genre_name) VALUES
    ('Drama'),
    ('Terror'),
    ('Comedia'),
    ('Romance'),
    ('Ciencia Ficción'),
    ('Fantasía'),
    ('Thriller'),
    ('Misterio');

-- Datos de ejemplo
INSERT INTO author (name, birthdate, phone, id_genre) VALUES
    ('Mauricio Figueroa', '1967-01-01', '2250-5555', 1),
    ('Joel Amaya',        '1997-12-01', '2250-5555', 2);