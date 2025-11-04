CREATE TABLE merchant(
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    merchantName VARCHAR(255) NOT NULL,
    description VARCHAR(255) NOT NULL,
    apiKey VARCHAR(255) UNIQUE NOT NULL,
    apiSecret VARCHAR(255) NOT NULL,
    createdAt DATE
    );