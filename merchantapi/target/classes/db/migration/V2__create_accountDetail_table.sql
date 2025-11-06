CREATE TABLE account_detail(
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    account_number VARCHAR(255) UNIQUE NOT NULL,
    bank VARCHAR(255) UNIQUE NOT NULL,
    bvn VARCHAR(255) UNIQUE NOT NULL,
    account_name VARCHAR(255) UNIQUE NOT NULL,
    initiated_time DATE
    );