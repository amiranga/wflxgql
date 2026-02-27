CREATE TABLE IF NOT EXISTS departments (
                                           id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                           name VARCHAR(255) NOT NULL,
    location VARCHAR(255) NOT NULL
    );

CREATE TABLE IF NOT EXISTS users (
                                     id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                     name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL,
    department_id BIGINT,
    FOREIGN KEY (department_id) REFERENCES departments(id)
    );

INSERT INTO departments (name, location) VALUES ('Engineering', 'Colombo');
INSERT INTO departments (name, location) VALUES ('Marketing', 'Gampaha');
INSERT INTO departments (name, location) VALUES ('Sales', 'Kandy');

INSERT INTO users (name, email, department_id) VALUES ('Amila Eranga', 'amila@example.com', 1);
INSERT INTO users (name, email, department_id) VALUES ('John Doe', 'john@example.com', 1);
INSERT INTO users (name, email, department_id) VALUES ('Jane Smith', 'jane@example.com', 2);