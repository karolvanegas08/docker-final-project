CREATE DATABASE IF NOT EXISTS school_db;

USE school_db;

CREATE TABLE IF NOT EXISTS students (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    email VARCHAR(100),
    career VARCHAR(100)
);

INSERT INTO students (name, email, career) VALUES
('Juan Perez', 'juan@gmail.com', 'Ingenieria'),
('Maria Lopez', 'maria@gmail.com', 'Software'),
('Carlos Ruiz', 'carlos@gmail.com', 'Sistemas');