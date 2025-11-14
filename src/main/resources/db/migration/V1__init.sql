CREATE TABLE IF NOT EXISTS todo (
    id           BIGSERIAL PRIMARY KEY,
    title        VARCHAR(255)      NOT NULL,
    description  TEXT,
    completed    BOOLEAN           NOT NULL DEFAULT FALSE
);
CREATE TABLE IF NOT EXISTS todo (
    id           BIGINT PRIMARY KEY,
    title        VARCHAR(255)      NOT NULL,
    description  TEXT,
    completed    BOOLEAN           NOT NULL DEFAULT FALSE
);

CREATE SEQUENCE IF NOT EXISTS Todo_SEQ
    START WITH 1
    INCREMENT BY 1;

ALTER TABLE todo
    ALTER COLUMN id SET DEFAULT nextval('Todo_SEQ');