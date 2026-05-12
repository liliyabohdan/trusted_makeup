-- Makeup Store App — Database Schema
-- MySQL 8.x
-- Run: source database/schema.sql

DROP DATABASE IF EXISTS IA;
CREATE DATABASE IA;
USE IA;

-- -------------------------------------------------------
-- Lookup tables
-- -------------------------------------------------------

CREATE TABLE IF NOT EXISTS table_zone (
    id_zone   INT         AUTO_INCREMENT PRIMARY KEY,
    name_zone VARCHAR(50) NOT NULL
);

-- Zone IDs are referenced by hardcoded values in FullFace.java:
-- 1 = Lips, 2 = Eyes, 3 = Face
INSERT INTO table_zone (name_zone) VALUES ('Lips'), ('Eyes'), ('Face');

CREATE TABLE IF NOT EXISTS table_type (
    id_type   INT          AUTO_INCREMENT PRIMARY KEY,
    type_name VARCHAR(100) NOT NULL
);

INSERT INTO table_type (type_name) VALUES
    ('Foundation'), ('Concealer'), ('Blush'), ('Bronzer'),
    ('Lipstick'), ('Lip Gloss'), ('Lip Liner'),
    ('Mascara'), ('Eyeliner'), ('Eyeshadow'), ('Eyebrow Pencil');

CREATE TABLE IF NOT EXISTS table_mua (
    id_mua   INT          AUTO_INCREMENT PRIMARY KEY,
    name_mua VARCHAR(100) NOT NULL
);

INSERT INTO table_mua (name_mua) VALUES
    ('Charlotte Tilbury'), ('Fenty Beauty'), ('MAC'), ('NYX'), ('NARS');

CREATE TABLE IF NOT EXISTS table_brand (
    id_brand   INT          AUTO_INCREMENT PRIMARY KEY,
    name_brand VARCHAR(100) NOT NULL
);

INSERT INTO table_brand (name_brand) VALUES
    ('Charlotte Tilbury'), ('Fenty Beauty'), ('MAC Cosmetics'),
    ('NYX Professional Makeup'), ('NARS Cosmetics');

-- -------------------------------------------------------
-- Products
-- -------------------------------------------------------

CREATE TABLE IF NOT EXISTS Product (
    id_product   INT          AUTO_INCREMENT PRIMARY KEY,
    name_product VARCHAR(150) NOT NULL,
    description  TEXT,
    price        INT          NOT NULL,
    type_product INT          NOT NULL,
    mua          INT          NOT NULL,
    brand        INT          NOT NULL,
    zone         INT          NOT NULL,
    FOREIGN KEY (type_product) REFERENCES table_type(id_type),
    FOREIGN KEY (mua)          REFERENCES table_mua(id_mua),
    FOREIGN KEY (brand)        REFERENCES table_brand(id_brand),
    FOREIGN KEY (zone)         REFERENCES table_zone(id_zone)
);

INSERT INTO Product (name_product, description, price, type_product, mua, brand, zone) VALUES
    ('Ruby Woo Lipstick',    'Iconic matte red lipstick',                          22, 5, 3, 3, 1),
    ('Butter Gloss',         'Non-sticky lip gloss with a buttery finish',         12, 6, 4, 4, 1),
    ('Climax Mascara',       'Extreme volume mascara',                             27, 8, 4, 4, 2),
    ('Audacious Mascara',    'Lengthening and volumizing mascara',                 29, 8, 5, 5, 2),
    ('Flawless Filter',      'Complexion enhancer with a blurred, glowy finish',  45, 1, 1, 1, 3),
    ('Pro Filt''r Foundation','Full-coverage matte foundation for all skin tones', 38, 1, 2, 2, 3);

-- -------------------------------------------------------
-- Users / Admins
-- p_type: 'u' = user, 'a' = admin
-- p_fav:  comma-separated list of favourite product IDs
-- -------------------------------------------------------

CREATE TABLE IF NOT EXISTS Person (
    p_id       INT          AUTO_INCREMENT PRIMARY KEY,
    p_name     VARCHAR(100) NOT NULL,
    p_surname  VARCHAR(100) NOT NULL,
    p_login    VARCHAR(100) NOT NULL UNIQUE,
    p_password VARCHAR(255) NOT NULL,
    p_type     CHAR(1)      NOT NULL DEFAULT 'u',
    p_fav      VARCHAR(1000) DEFAULT ''
);

-- Default admin account — change the password before use
INSERT INTO Person (p_name, p_surname, p_login, p_password, p_type)
VALUES ('Admin', 'Admin', 'admin', 'admin123', 'a');

-- -------------------------------------------------------
-- Full Face sets
-- Each set is stored as 3 rows (one per product: lips, eyes, face)
-- grouped by name_ff + user_id
-- -------------------------------------------------------

CREATE TABLE IF NOT EXISTS FullFace (
    id       INT          AUTO_INCREMENT PRIMARY KEY,
    name_ff  VARCHAR(150) NOT NULL,
    user_id  INT          NOT NULL,
    product_id INT        NOT NULL,
    FOREIGN KEY (user_id)    REFERENCES Person(p_id)  ON DELETE CASCADE,
    FOREIGN KEY (product_id) REFERENCES Product(id_product) ON DELETE CASCADE
);
