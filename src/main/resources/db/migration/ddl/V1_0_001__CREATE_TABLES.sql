create table flight
(
    id            BIGSERIAL PRIMARY KEY NOT NULL,
    creation_date TIMESTAMP             NOT NULL,
    update_date   TIMESTAMP,
    carrier       VARCHAR(255)          NOT NULL,
    flight_number VARCHAR(255) UNIQUE   NOT NULL,
    flight_date   DATE                  NOT NULL,
    origin        VARCHAR(255)          NOT NULL,
    destination   VARCHAR(255)          NOT NULL
);

create table app_user
(
    id            BIGSERIAL PRIMARY KEY NOT NULL,
    creation_date TIMESTAMP             NOT NULL,
    update_date   TIMESTAMP,
    username      VARCHAR(255)          NOT NULL,
    password      VARCHAR(255)          NOT NULL,
    role          VARCHAR(50)           NOT NULL
);
