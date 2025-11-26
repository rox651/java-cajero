CREATE DATABASE IF NOT EXISTS cajero_db;
USE cajero_db;

CREATE TABLE IF NOT EXISTS products (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    price DOUBLE NOT NULL,
    processing_time_ms INT NOT NULL
);

INSERT INTO products (name, price, processing_time_ms) VALUES
('Leche', 3.5, 500),
('Pan', 1.2, 300),
('Huevos', 4.0, 700),
('Queso', 5.0, 600),
('Cafe', 8.0, 900);


