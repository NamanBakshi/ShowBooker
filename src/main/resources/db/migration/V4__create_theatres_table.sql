-- V4: theatres table. Must match the Theatre entity (ddl-auto=validate checks it).
-- Many theatres -> one city: the foreign key lives here, on the "many" side.
CREATE TABLE theatres (
    id      BIGINT       NOT NULL AUTO_INCREMENT,
    name    VARCHAR(200) NOT NULL,
    address VARCHAR(500),
    city_id BIGINT       NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT fk_theatres_city FOREIGN KEY (city_id) REFERENCES cities (id)
);
