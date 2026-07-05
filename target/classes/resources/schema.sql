CREATE TABLE IF NOT EXISTS products(
                                       id INT AUTO_INCREMENT PRIMARY KEY,
                                       sku VARCHAR(20) UNIQUE,
    name VARCHAR(100),
    category VARCHAR(100),
    price DECIMAL(10,2),
    stock_quantity INT
    );