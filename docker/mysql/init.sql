CREATE DATABASE IF NOT EXISTS cinema_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
CREATE DATABASE IF NOT EXISTS user_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
CREATE DATABASE IF NOT EXISTS booking_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
CREATE DATABASE IF NOT EXISTS notification_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE cinema_db;
CREATE TABLE IF NOT EXISTS showtimes (
    id BIGINT NOT NULL AUTO_INCREMENT,
    movie_name VARCHAR(255) NOT NULL,
    cinema_name VARCHAR(255) NOT NULL,
    room_name VARCHAR(255) NOT NULL,
    start_time VARCHAR(255) NOT NULL,
    price BIGINT NOT NULL,
    PRIMARY KEY (id)
);

INSERT INTO showtimes (id, movie_name, cinema_name, room_name, start_time, price) VALUES
    (1, 'Avatar', 'CGV Vincom', 'Room 1', '2026-12-15 19:00', 90000),
    (2, 'Doraemon', 'CGV Aeon', 'Room 2', '2026-12-15 17:30', 75000),
    (3, 'Conan', 'Lotte Cinema', 'Room 3', '2026-12-15 18:15', 85000),
    (4, 'Spider-Man', 'Galaxy Nguyen Du', 'Room 1', '2026-12-15 20:00', 95000),
    (5, 'Avengers', 'BHD Star', 'IMAX 1', '2026-12-15 21:00', 100000)
ON DUPLICATE KEY UPDATE movie_name = VALUES(movie_name);

USE user_db;
CREATE TABLE IF NOT EXISTS users (
    id BIGINT NOT NULL AUTO_INCREMENT,
    full_name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    phone VARCHAR(255),
    status BIT(1) NOT NULL DEFAULT 1,
    PRIMARY KEY (id)
);

INSERT INTO users (id, full_name, email, phone, status) VALUES
    (1, 'Nguyen Van An', 'an.nguyen@example.com', '0901234561', 1),
    (2, 'Tran Thi Binh', 'binh.tran@example.com', '0901234562', 1),
    (3, 'Le Van Cuong', 'cuong.le@example.com', '0901234563', 1),
    (4, 'Pham Minh Duc', 'duc.pham@example.com', '0901234564', 1),
    (5, 'Hoang Van Nam', 'nam.hoang@example.com', '0901234565', 1)
ON DUPLICATE KEY UPDATE full_name = VALUES(full_name);

USE notification_db;
CREATE TABLE IF NOT EXISTS notifications (
    id BIGINT NOT NULL AUTO_INCREMENT,
    booking_id BIGINT NOT NULL,
    user_id BIGINT NOT NULL,
    customer_name VARCHAR(255) NOT NULL,
    message VARCHAR(500) NOT NULL,
    status VARCHAR(50) NOT NULL,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    UNIQUE KEY uk_notifications_booking_id (booking_id)
);
