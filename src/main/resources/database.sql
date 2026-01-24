CREATE DATABASE IF NOT EXISTS revworkforce;
USE revworkforce;

CREATE TABLE IF NOT EXISTS users (
    emp_id VARCHAR(10) PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    email VARCHAR(100),
    department VARCHAR(50),
    password VARCHAR(100) NOT NULL,
    role ENUM('EMPLOYEE','MANAGER','ADMIN') NOT NULL,
    designation VARCHAR(50),
    status ENUM('ACTIVE','INACTIVE') DEFAULT 'ACTIVE',
    manager_id VARCHAR(10),
    FOREIGN KEY (manager_id) REFERENCES users(emp_id)
);



CREATE TABLE IF NOT EXISTS employee_profiles (
    emp_id VARCHAR(10) PRIMARY KEY,
    phone VARCHAR(20),
    address VARCHAR(255),
    emergency_contact VARCHAR(50),
    manager_id VARCHAR(10),
    FOREIGN KEY (emp_id) REFERENCES users(emp_id),
    FOREIGN KEY (manager_id) REFERENCES users(emp_id)
);



CREATE TABLE IF NOT EXISTS notifications (
    id INT AUTO_INCREMENT PRIMARY KEY,
    emp_id VARCHAR(10),
    message VARCHAR(255),
    is_read BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (emp_id) REFERENCES users(emp_id)
);



CREATE TABLE IF NOT EXISTS leave_balance (
    emp_id VARCHAR(10) PRIMARY KEY,
    casual INT DEFAULT 10,
    sick INT DEFAULT 10,
    paid INT DEFAULT 10,
    FOREIGN KEY (emp_id) REFERENCES users(emp_id)
);


CREATE TABLE IF NOT EXISTS leave_requests (
    id INT AUTO_INCREMENT PRIMARY KEY,
    emp_id VARCHAR(10),
    leave_type ENUM('CASUAL','SICK','PAID') NOT NULL,
    start_date DATE,
    end_date DATE,
    reason VARCHAR(255),
    status ENUM('PENDING','APPROVED','REJECTED','CANCELLED') DEFAULT 'PENDING',
    applied_on TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (emp_id) REFERENCES users(emp_id)
);

CREATE TABLE IF NOT EXISTS holidays (
    id INT AUTO_INCREMENT PRIMARY KEY,
    holiday_date DATE,
    name VARCHAR(100)
);


ALTER TABLE leave_requests ADD manager_comment VARCHAR(255) DEFAULT NULL;
CREATE TABLE IF NOT EXISTS designations (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) UNIQUE NOT NULL
);
CREATE TABLE IF NOT EXISTS performance_reviews (
    id INT AUTO_INCREMENT PRIMARY KEY,
    emp_id VARCHAR(10),
    deliverables TEXT,
    accomplishments TEXT,
    self_rating INT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    manager_rating INT DEFAULT NULL,
    manager_comment TEXT DEFAULT NULL,
    FOREIGN KEY (emp_id) REFERENCES users(emp_id)
);


CREATE TABLE IF NOT EXISTS employee_goals (
    id INT AUTO_INCREMENT PRIMARY KEY,
    emp_id VARCHAR(10),
    description VARCHAR(255),
    deadline DATE,
    priority ENUM('LOW','MEDIUM','HIGH'),
    metrics TEXT,
    status ENUM('NOT_STARTED','IN_PROGRESS','COMPLETED') DEFAULT 'NOT_STARTED',
    FOREIGN KEY (emp_id) REFERENCES users(emp_id)
);
CREATE TABLE IF NOT EXISTS audit_logs (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id VARCHAR(10),
    action VARCHAR(255),
    details TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(emp_id)
);
CREATE TABLE IF NOT EXISTS attendance (
    id INT AUTO_INCREMENT PRIMARY KEY,
    emp_id VARCHAR(10),
    date DATE,
    status ENUM('PRESENT', 'ABSENT', 'WFH', 'LEAVE') DEFAULT 'PRESENT',
    CHECK (status IN ('PRESENT', 'ABSENT', 'WFH', 'LEAVE')),
    FOREIGN KEY (emp_id) REFERENCES users(emp_id)
);
CREATE TABLE IF NOT EXISTS audit_logs (
    id INT AUTO_INCREMENT PRIMARY KEY,
    action VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
CREATE TABLE IF NOT EXISTS goals (
    id INT AUTO_INCREMENT PRIMARY KEY,
    emp_id VARCHAR(20) NOT NULL,
    description TEXT NOT NULL,
    deadline DATE,
    priority VARCHAR(50),
    metrics TEXT,
    status VARCHAR(50) DEFAULT 'Pending'
);
CREATE TABLE IF NOT EXISTS review_cycles (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    start_date DATE NOT NULL,
    end_date DATE NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
