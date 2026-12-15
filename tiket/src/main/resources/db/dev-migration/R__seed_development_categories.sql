INSERT INTO categories (name) VALUES
('Anti Aging'), ('Leadership'), ('Relationship'), ('Parenthood')
ON CONFLICT (name) DO NOTHING;