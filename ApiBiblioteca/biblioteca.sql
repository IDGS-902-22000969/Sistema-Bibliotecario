CREATE DATABASE IF NOT EXISTS biblioteca;

USE biblioteca;


CREATE TABLE IF NOT EXISTS libros(

    id INT AUTO_INCREMENT PRIMARY KEY,

    titulo VARCHAR(150) NOT NULL,

    autor VARCHAR(100) NOT NULL,

    editorial VARCHAR(100) NOT NULL,

    anio INT NOT NULL

);


INSERT INTO libros(titulo, autor, editorial, anio)
VALUES
('Clean Code','Robert Martin','Prentice Hall',2008),
('Kotlin en Acción','Dmitry Jemerov','Manning',2017);