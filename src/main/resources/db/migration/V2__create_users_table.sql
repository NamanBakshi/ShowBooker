-- V2: users table. Must match the User entity (ddl-auto=validate checks it).
CREATE TABLE users (
    id         BIGINT       NOT NULL AUTO_INCREMENT,
    name       VARCHAR(255) NOT NULL,
    email      VARCHAR(255) NOT NULL,
    password   VARCHAR(255) NOT NULL,
    phone      VARCHAR(20),
    role       ENUM('USER', 'ADMIN') NOT NULL DEFAULT 'USER',
    created_at DATETIME,
    PRIMARY KEY (id),
    CONSTRAINT uq_users_email UNIQUE (email)
);
