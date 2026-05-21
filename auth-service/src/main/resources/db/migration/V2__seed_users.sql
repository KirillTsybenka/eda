INSERT INTO users (email, password_hash, role)
SELECT 'user1@test.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 'USER'
WHERE NOT EXISTS (SELECT 1 FROM users WHERE email = 'user1@test.com');

INSERT INTO users (email, password_hash, role)
SELECT 'user2@test.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 'USER'
WHERE NOT EXISTS (SELECT 1 FROM users WHERE email = 'user2@test.com');

INSERT INTO users (email, password_hash, role)
SELECT 'user3@test.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 'USER'
WHERE NOT EXISTS (SELECT 1 FROM users WHERE email = 'user3@test.com');
