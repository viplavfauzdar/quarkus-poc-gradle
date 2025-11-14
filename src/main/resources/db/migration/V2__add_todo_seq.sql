-- Create the sequence Hibernate expects for PanacheEntity Todo
CREATE SEQUENCE IF NOT EXISTS Todo_SEQ
    START WITH 1
    INCREMENT BY 1;

-- Make sure the id column uses that sequence by default
ALTER TABLE todo
    ALTER COLUMN id SET DEFAULT nextval('Todo_SEQ');