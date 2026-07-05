CREATE TABLE IF NOT EXISTS products(
                                       id INT AUTO_INCREMENT PRIMARY KEY,
                                       sku VARCHAR(20) UNIQUE,
    name VARCHAR(100),
    category VARCHAR(100),
    price DECIMAL(10,2),
    stock_quantity INT
    );

CREATE TABLE IF NOT EXISTS customers(
                                        id INT AUTO_INCREMENT PRIMARY KEY,
                                        name VARCHAR(100),
    email VARCHAR(100),
    phone VARCHAR(20)
    );

CREATE TABLE IF NOT EXISTS orders(
                                     id INT AUTO_INCREMENT PRIMARY KEY,
                                     customer_id INT,
                                     order_date TIMESTAMP,
                                     total_amount DECIMAL(10,2)
    );