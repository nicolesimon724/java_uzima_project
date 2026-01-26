DROP DATABASE IF EXISTS uzima;
CREATE DATABASE uzima;
USE uzima;

-- clients table
CREATE TABLE clients (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(150) NOT NULL,
    category ENUM('Industrial','Commercial','Domestic') NOT NULL,
    address VARCHAR(255),
    phone VARCHAR(50),
    borehole_location VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- drilling_types
CREATE TABLE drilling_types (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    down_payment DECIMAL(12,2) NOT NULL
);

-- pump_types
CREATE TABLE pump_types (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    base_cost DECIMAL(12,2) NOT NULL
);

-- tank_charges
CREATE TABLE tank_charges (
    id INT AUTO_INCREMENT PRIMARY KEY,
    capacity_litres INT NOT NULL,
    cost DECIMAL(12,2) NOT NULL
);

-- plumbing_charges
CREATE TABLE plumbing_charges (
    id INT AUTO_INCREMENT PRIMARY KEY,
    pipe_type VARCHAR(100) NOT NULL,
    cost_per_meter DECIMAL(10,2) NOT NULL,
    outlet_cost DECIMAL(10,2) NOT NULL
);

-- transactions (services requested)
CREATE TABLE transactions (
    id INT AUTO_INCREMENT PRIMARY KEY,
    client_id INT NOT NULL,
    drilling_type_id INT,
    pump_type_id INT,
    tank_charge_id INT,
    plumbing_id INT,
    depth_m INT DEFAULT 0,
    height_m INT DEFAULT 0,
    pipe_length_m DECIMAL(8,2) DEFAULT 0,
    pipe_diameter_in DECIMAL(6,2) DEFAULT 0,
    outlets INT DEFAULT 0,
    survey_fee DECIMAL(12,2) DEFAULT 0,
    local_authority_fee DECIMAL(12,2) DEFAULT 0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (client_id) REFERENCES clients(id) ON DELETE CASCADE,
    FOREIGN KEY (drilling_type_id) REFERENCES drilling_types(id),
    FOREIGN KEY (pump_type_id) REFERENCES pump_types(id),
    FOREIGN KEY (tank_charge_id) REFERENCES tank_charges(id),
    FOREIGN KEY (plumbing_id) REFERENCES plumbing_charges(id)
);

-- payments
CREATE TABLE payments (
    id INT AUTO_INCREMENT PRIMARY KEY,
    transaction_id INT NOT NULL,
    amount DECIMAL(12,2) NOT NULL,
    paid_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    method VARCHAR(50),
    FOREIGN KEY (transaction_id) REFERENCES transactions(id) ON DELETE CASCADE
);

-- Populate reference tables with rates according to the problem statement

INSERT INTO drilling_types (name, down_payment) VALUES
('Symmetric drilling', 130000.00),
('Core drilling', 225000.00),
('Geo-Technical drilling', 335000.00);

INSERT INTO pump_types (name, base_cost) VALUES
('Submersible electric pump', 90000.00),
('Solar pump', 65000.00),
('Hand pump', 30000.00);

INSERT INTO tank_charges (capacity_litres, cost) VALUES
(1000, 25000.00),
(2000, 40000.00),
(5000, 90000.00);

INSERT INTO plumbing_charges (pipe_type, cost_per_meter, outlet_cost) VALUES
('PVC', 250.00, 500.00),
('Galvanized', 400.00, 800.00),
('Copper', 1200.00, 1500.00);

-- Sample client
INSERT INTO clients (name, category, address, phone, borehole_location) VALUES
('Mary Njeri', 'Domestic', 'Nairobi, Westlands', '0712345678', 'Plot 12 near river'),
('ABC Industries', 'Industrial', 'Mombasa Industrial Park', '0722211122', 'Factory site A'),
('Shop Co', 'Commercial', 'Kisumu CBD', '0733334444', 'Rooftop A');

-- Sample transaction for Mary Njeri (domestic)
INSERT INTO transactions
 (client_id, drilling_type_id, pump_type_id, tank_charge_id, plumbing_id, depth_m, height_m, pipe_length_m, pipe_diameter_in, outlets, survey_fee, local_authority_fee)
VALUES
(1, 1, 1, 1, 1, 45, 10, 30.5, 1.5, 2, 7000, 10000),
(2, 3, 2, 3, 2, 250, 12, 100, 2.0, 10, 20000, 50000),
(3, 2, 3, 2, 1, 120, 6, 40, 1.0, 4, 15000, 30000);

-- sample payments
INSERT INTO payments (transaction_id, amount, method) VALUES
(1, 150000.00, 'Mpesa'),
(2, 500000.00, 'Bank Transfer'),
(3, 250000.00, 'Mpesa');


