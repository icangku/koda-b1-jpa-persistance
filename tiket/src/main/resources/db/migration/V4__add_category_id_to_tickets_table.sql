ALTER TABLE tickets ADD COLUMN category_id BIGINT;
ALTER TABLE tickets ADD CONSTRAINT fk_tickets_categories
    FOREIGN KEY(category_id)
    REFERENCES categories (id)
    ON DELETE RESTRICT;

CREATE INDEX idx_tickets_category_id
    ON tickets (category_id);