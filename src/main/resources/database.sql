CREATE DATABASE IF NOT EXISTS revworkforce;
USE revworkforce;

CREATE TABLE IF NOT EXISTS users (
    emp_id VARCHAR(10) PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    email VARCHAR(100),
    department VARCHAR(50),
    password VARCHAR(100) NOT NULL,
    role ENUM('EMPLOYEE','MANAGER','ADMIN') NOT NULL
);

INSERT INTO users (emp_id, name, email, department, password, role) VALUES
('E101', 'John Employee', 'john@company.com', 'IT', '123', 'EMPLOYEE'),
('M201', 'Sarah Manager', 'sarah@company.com', 'HR', '123', 'MANAGER'),
('A301', 'Alice Admin', 'alice@company.com', 'Admin', '123', 'ADMIN');

CREATE TABLE IF NOT EXISTS employee_profiles (
    emp_id VARCHAR(10) PRIMARY KEY,
    phone VARCHAR(20),
    address VARCHAR(255),
    emergency_contact VARCHAR(50),
    manager_id VARCHAR(10),
    FOREIGN KEY (emp_id) REFERENCES users(emp_id),
    FOREIGN KEY (manager_id) REFERENCES users(emp_id)
);

INSERT INTO employee_profiles VALUES
('E101', '9876543210', 'Hyderabad', 'Mom: 9999999999', 'M201'),
('M201', '9123456789', 'Bangalore', 'Dad: 8888888888', 'A301'),
('A301', '9000000000', 'Delhi', 'Friend: 7777777777', NULL);

CREATE TABLE IF NOT EXISTS notifications (
    id INT AUTO_INCREMENT PRIMARY KEY,
    emp_id VARCHAR(10),
    message VARCHAR(255),
    is_read BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (emp_id) REFERENCES users(emp_id)
);

INSERT INTO notifications (emp_id, message) VALUES
('E101', 'Welcome to the company portal!'),
('E101', 'New holiday calendar available'),
('M201', 'Team performance review pending');
