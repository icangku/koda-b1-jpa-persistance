CREATE TABLE file_metadata (
    id UUID PRIMARY KEY,
    ticket_id BIGINT NOT NULL,
    original_filename TEXT NOT NULL,
    "content-type" VARCHAR(150) NOT NULL,
    file_size BIGINT NOT NULL,
    created_at TIMESTAMPTZ NOT NULL,
    CONSTRAINT fk_file_metadata_ticket
        FOREIGN KEY (ticket_id) REFERENCES tickets (id) ON DELETE CASCADE
);
