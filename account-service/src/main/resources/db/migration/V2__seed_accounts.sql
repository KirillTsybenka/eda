INSERT INTO accounts (user_id, currency, balance)
SELECT 1, 'RUB', 100000.00 WHERE (SELECT COUNT(*) FROM accounts) = 0;
INSERT INTO accounts (user_id, currency, balance)
SELECT 1, 'RUB', 50000.00 WHERE (SELECT COUNT(*) FROM accounts) = 1;
INSERT INTO accounts (user_id, currency, balance)
SELECT 2, 'RUB', 75000.00 WHERE (SELECT COUNT(*) FROM accounts) = 2;
INSERT INTO accounts (user_id, currency, balance)
SELECT 2, 'RUB', 25000.00 WHERE (SELECT COUNT(*) FROM accounts) = 3;
INSERT INTO accounts (user_id, currency, balance)
SELECT 3, 'RUB', 30000.00 WHERE (SELECT COUNT(*) FROM accounts) = 4;
INSERT INTO accounts (user_id, currency, balance)
SELECT 3, 'RUB', 10000.00 WHERE (SELECT COUNT(*) FROM accounts) = 5;
