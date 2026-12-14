-- V1: movies table. Must match the Movie entity (ddl-auto=validate checks it).
CREATE TABLE movies (
    id               BIGINT        NOT NULL AUTO_INCREMENT,
    title            VARCHAR(200)  NOT NULL,
    description      VARCHAR(2000),
    language         VARCHAR(50)   NOT NULL,
    genre            VARCHAR(50)   NOT NULL,
    duration_minutes INT           NOT NULL,
    release_date     DATE,
    certificate      ENUM('U', 'UA', 'A') NOT NULL,
    PRIMARY KEY (id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;
