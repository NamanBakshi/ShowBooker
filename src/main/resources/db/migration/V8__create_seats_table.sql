-- V8: seats table. Must match the Seat entity (ddl-auto=validate checks it).
-- Many seats -> one screen: the foreign key lives here.
-- seat_row / seat_col because ROW is a reserved word in MySQL 8.
CREATE TABLE seats (
    id          BIGINT      NOT NULL AUTO_INCREMENT,
    seat_number VARCHAR(10) NOT NULL,
    seat_row    VARCHAR(5),
    seat_col    INT,
    seat_type   ENUM('REGULAR', 'PREMIUM', 'VIP'),
    screen_id   BIGINT      NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT uq_seats_screen_seat_number UNIQUE (screen_id, seat_number),
    CONSTRAINT fk_seats_screen FOREIGN KEY (screen_id) REFERENCES screens (id)
);
