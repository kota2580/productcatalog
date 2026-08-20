DROP DATABASE IF EXISTS productcatalog;

CREATE DATABASE IF NOT EXISTS productcatalog;

USE productcatalog;

CREATE TABLE IF NOT EXISTS products (
    productId INT PRIMARY KEY AUTO_INCREMENT,
    productName VARCHAR(100) NOT NULL,
    category VARCHAR(100),
    price DOUBLE,
    quantity INT
);

INSERT INTO products (productName, category, price, quantity)
VALUES
('Laptop', 'Electronics', 65000.00, 10),
('Smartphone', 'Electronics', 35000.00, 25),
('Headphones', 'Accessories', 2500.00, 40),
('Keyboard', 'Accessories', 1500.00, 30),
('Mouse', 'Accessories', 800.00, 50),
('Monitor', 'Electronics', 18000.00, 15),
('Printer', 'Electronics', 12000.00, 8),
('Office Chair', 'Furniture', 7500.00, 12);