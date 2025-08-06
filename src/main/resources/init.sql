CREATE TABLE IF NOT EXISTS cities (
    id UUID PRIMARY KEY,
    title VARCHAR(255),
    is_deleted BOOLEAN,
    country_id UUID
);