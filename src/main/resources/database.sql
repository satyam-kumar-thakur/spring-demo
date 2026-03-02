-- Seed demo products for H2. Insert required NOT NULL columns so SQL runs with the JPA schema.
INSERT INTO todos (name, description, price, quantity, category, sku, active, created_at, updated_at)
VALUES ('Widget', 'Demo widget product', 9.99, 100, 'tools', 'WID-001', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO todos (name, description, price, quantity, category, sku, active, created_at, updated_at)
VALUES ('Gadget', 'Demo gadget product', 19.95, 50, 'gadgets', 'GAD-002', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
