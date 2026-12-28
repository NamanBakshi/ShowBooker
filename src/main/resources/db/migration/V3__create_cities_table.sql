-- V3: cities table. Must match the City entity (ddl-auto=validate checks it).
CREATE TABLE cities (
    id   BIGINT       NOT NULL AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT uq_cities_name UNIQUE (name)
);
