INSERT INTO roles (name, description)
VALUES ('ROLE_OWNER', 'Restaurant owner')
ON CONFLICT (name) DO NOTHING;
