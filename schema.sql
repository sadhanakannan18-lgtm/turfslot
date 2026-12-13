CREATE DATABASE turfslot;
USE turfslot;

CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    password_hash VARCHAR(100) NOT NULL,
    role ENUM('PLAYER','OWNER') NOT NULL
);

CREATE TABLE turfs (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    owner_id BIGINT NOT NULL,
    name VARCHAR(100) NOT NULL,
    location VARCHAR(150) NOT NULL,
    price_per_hour DECIMAL(8,2) NOT NULL,
    open_time TIME NOT NULL,
    close_time TIME NOT NULL,
    FOREIGN KEY (owner_id) REFERENCES users(id)
);

CREATE TABLE bookings (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    turf_id BIGINT NOT NULL,
    player_id BIGINT NOT NULL,
    booking_date DATE NOT NULL,
    start_time TIME NOT NULL,
    amount DECIMAL(8,2) NOT NULL,
    active TINYINT DEFAULT 1,
    FOREIGN KEY (turf_id) REFERENCES turfs(id),
    FOREIGN KEY (player_id) REFERENCES users(id),
    UNIQUE (turf_id, booking_date, start_time, active)
);