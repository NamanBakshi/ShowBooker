-- V5: screens table. Must match the Screen entity (ddl-auto=validate checks it).
-- Many screens -> one theatre: the foreign key lives here, on the "many" side.
CREATE TABLE screens (
    id          BIGINT       NOT NULL AUTO_INCREMENT,
    name        VARCHAR(100) NOT NULL,
    total_seats INT,
    theatre_id  BIGINT       NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT fk_screens_theatre FOREIGN KEY (theatre_id) REFERENCES theatres (id)
);
