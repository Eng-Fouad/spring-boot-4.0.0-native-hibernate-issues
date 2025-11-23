ALTER TABLE tenants ALTER COLUMN creator_user_id INT NULL;

-- noinspection SqlInsertValues
INSERT INTO tenants (code)
VALUES ('abc'), ('def');

INSERT INTO roles (id, name)
VALUES (1, 'VIEWER'), (2, 'WRITER'), (3, 'ADMIN');

ALTER TABLE users ALTER COLUMN creator_user_id INT NULL;

INSERT INTO users (username, hashed_password, tenant_id)
VALUES ('admin', 'wrofnfjnsflksdnmflsdknfsd', 1);

UPDATE users
SET creator_user_id = 1
WHERE id = 1;

ALTER TABLE users ALTER COLUMN creator_user_id INT NOT NULL;


INSERT INTO users (username, hashed_password, tenant_id, creator_user_id)
VALUES
('user1', 'dgfdgfdgdsdfsefsgsfdgfdgf', 1, 1),
('user2', 'kmdskffsdjonosdfnfjkwefef', 1, 1);

INSERT INTO user_roles (user_id, role_id)
VALUES (1, 1), (2, 2), (3, 3);

UPDATE tenants
SET creator_user_id = 1
WHERE id = 1 OR id = 2;

ALTER TABLE tenants ALTER COLUMN creator_user_id INT NOT NULL;