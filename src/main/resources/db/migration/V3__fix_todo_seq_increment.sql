-- Align the Todo_SEQ increment size with Hibernate's expectation (50)
ALTER SEQUENCE Todo_SEQ
    INCREMENT BY 50;