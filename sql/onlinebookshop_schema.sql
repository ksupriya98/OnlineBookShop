-- Online Book Shop – MySQL schema
-- Database: onlinebookshop
-- Run: mysql -u root -p < sql/onlinebookshop_schema.sql

CREATE DATABASE IF NOT EXISTS onlinebookshop
    DEFAULT CHARACTER SET utf8mb4
    DEFAULT COLLATE utf8mb4_unicode_ci;

USE onlinebookshop;

-- Admin: book catalog and library copies (stock)
DROP TABLE IF EXISTS purchases;
DROP TABLE IF EXISTS books;

CREATE TABLE books (
    id          INT             NOT NULL AUTO_INCREMENT,
    name        VARCHAR(255)    NOT NULL,
    author      VARCHAR(255)    NOT NULL,
    copies      INT             NOT NULL DEFAULT 0 COMMENT 'Library stock / available copies',
    PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Customer: purchase history with date & time
CREATE TABLE purchases (
    id              INT             NOT NULL AUTO_INCREMENT,
    book_id         INT             NOT NULL,
    purchase_date   DATETIME        NOT NULL COMMENT 'Recorded via java.util.Calendar',
    PRIMARY KEY (id),
    CONSTRAINT fk_purchases_book
        FOREIGN KEY (book_id) REFERENCES books (id)
        ON DELETE RESTRICT
        ON UPDATE CASCADE,
    INDEX idx_purchases_book_id (book_id),
    INDEX idx_purchases_date (purchase_date)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Optional sample data for testing
INSERT INTO books (name, author, copies) VALUES
    ('The Great Gatsby', 'F. Scott Fitzgerald', 10),
    ('To Kill a Mockingbird', 'Harper Lee', 5),
    ('1984', 'George Orwell', 8);
