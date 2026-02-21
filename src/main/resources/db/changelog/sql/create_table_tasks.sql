--liquibase formatted sql

--changeset pestov:1
CREATE TABLE tasks (
                       id  BIGSERIAL PRIMARY KEY,
                       raw TEXT NOT NULL,
                       task_type VARCHAR(50) NOT NULL,
                       execution_date TIMESTAMP WITH TIME ZONE NOT NULL
);

CREATE INDEX idx_tasks_execution_date ON tasks(execution_date);


