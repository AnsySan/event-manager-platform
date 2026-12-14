CREATE TABLE locations
(
    id          BIGSERIAL PRIMARY KEY,
    name        VARCHAR(255) NOT NULL,
    address     VARCHAR(500) NOT NULL,
    capacity    INTEGER NOT NULL CHECK (capacity >= 5),
    description TEXT
);