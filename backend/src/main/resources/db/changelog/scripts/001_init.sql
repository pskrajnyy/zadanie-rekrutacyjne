CREATE TABLE IF NOT EXISTS request_information
(
    id       BIGSERIAL,
    currency VARCHAR(255),
    name     VARCHAR(255),
    date     TIMESTAMP,
    rate     DECIMAL(12, 4),
    CONSTRAINT pk_requestinformation PRIMARY KEY (id)
);