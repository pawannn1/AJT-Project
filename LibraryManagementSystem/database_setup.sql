-- Create the library database
CREATE DATABASE IF NOT EXISTS library_db;
USE library_db;

-- Create books table
CREATE TABLE IF NOT EXISTS books (
    id INT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(255) NOT NULL,
    author VARCHAR(255) NOT NULL,
    publisher VARCHAR(255) NOT NULL,
    quantity INT NOT NULL
);

-- Create members table
CREATE TABLE IF NOT EXISTS members (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    phone VARCHAR(20) NOT NULL
);

-- Create issued_books table
CREATE TABLE IF NOT EXISTS issued_books (
    id INT PRIMARY KEY AUTO_INCREMENT,
    book_id INT NOT NULL,
    member_id INT NOT NULL,
    issue_date DATE NOT NULL,
    return_date DATE,
    FOREIGN KEY (book_id) REFERENCES books(id),
    FOREIGN KEY (member_id) REFERENCES members(id)
);

-- Insert sample books
INSERT INTO books (title, author, publisher, quantity) VALUES
('Java Programming', 'John Smith', 'Tech Publishing', 5),
('Web Development Basics', 'Sarah Johnson', 'Code Press', 3),
('Database Design', 'Michael Brown', 'Data Books', 4);

-- Insert sample members
INSERT INTO members (name, email, phone) VALUES
('Alice Cooper', 'alice@email.com', '1234567890'),
('Bob Wilson', 'bob@email.com', '9876543210');