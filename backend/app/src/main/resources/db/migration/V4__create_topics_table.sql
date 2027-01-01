CREATE TABLE topics
(
    id          UUID                     NOT NULL,
    title       VARCHAR(150)             NOT NULL,
    description VARCHAR(1000),
    created_at  TIMESTAMP WITH TIME ZONE NOT NULL,
    updated_at  TIMESTAMP WITH TIME ZONE NOT NULL,

    CONSTRAINT pk_topics PRIMARY KEY (id),
    CONSTRAINT uk_topics_title UNIQUE (title)
);
