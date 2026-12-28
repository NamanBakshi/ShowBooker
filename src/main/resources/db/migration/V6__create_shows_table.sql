-- V6: shows table. Must match the Show entity (ddl-auto=validate checks it).
-- A show = one movie playing on one screen at a date/time. Both FKs live here (the "many" side).
CREATE TABLE shows (
    id           BIGINT NOT NULL AUTO_INCREMENT,
    movie_id     BIGINT NOT NULL,
    screen_id    BIGINT NOT NULL,
    show_date    DATE   NOT NULL,
    start_time   TIME   NOT NULL,
    end_time     TIME,
    ticket_price DECIMAL(10, 2),
    PRIMARY KEY (id),
    CONSTRAINT fk_shows_movie  FOREIGN KEY (movie_id)  REFERENCES movies (id),
    CONSTRAINT fk_shows_screen FOREIGN KEY (screen_id) REFERENCES screens (id)
);
