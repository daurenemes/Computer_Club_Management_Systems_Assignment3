CREATE TABLE accounts (
    account_id INT PRIMARY KEY,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    balance INT DEFAULT 0,
    pass VARCHAR(50)
);

CREATE TABLE computers (
    computer_id INT PRIMARY KEY,
    status VARCHAR(1) DEFAULT 'F'
);

INSERT INTO accounts (account_id, first_name, last_name, pass) VALUES
(1, 'Dauren', 'Alaukhan', 'dauren2025');

INSERT INTO computers (computer) VALUES 
(1),(2),(3),(4),(5);