-- Inserir roles
INSERT INTO roles (id, name) VALUES (1, 'ROLE_ADMIN');
INSERT INTO roles (id, name) VALUES (2, 'ROLE_USER');

-- Inserir usuário admin (senha: 123456)
INSERT INTO users (id, username, password) VALUES (1, 'admin', '123456');

-- Associar roles ao usuário admin
INSERT INTO user_roles (user_id, role_id) VALUES (1, 1);
INSERT INTO user_roles (user_id, role_id) VALUES (1, 2);