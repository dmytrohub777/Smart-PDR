CREATE TABLE learning_materials
(
    id         UUID                     NOT NULL,
    topic_id   UUID                     NOT NULL,
    title      VARCHAR(150)             NOT NULL,
    type       VARCHAR(20)              NOT NULL,
    content    TEXT,
    image_url  VARCHAR(500),
    created_at TIMESTAMP WITH TIME ZONE NOT NULL,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL,

    CONSTRAINT pk_learning_materials PRIMARY KEY (id),
    CONSTRAINT fk_learning_materials_topic FOREIGN KEY (topic_id) REFERENCES topics (id),
    CONSTRAINT chk_learning_materials_type CHECK (type IN ('TEXT', 'IMAGE', 'VIDEO', 'DOCUMENT'))
);

CREATE INDEX idx_learning_materials_topic_id
    ON learning_materials (topic_id);
