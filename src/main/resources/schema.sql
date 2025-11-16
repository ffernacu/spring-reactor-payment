CREATE TABLE IF NOT EXISTS payment (
    id INT AUTO_INCREMENT PRIMARY KEY,
    operation_number VARCHAR(255),
    concept VARCHAR(255),
    price DECIMAL,
    quantity INT,
    discount DECIMAL,
    status VARCHAR(255)
);