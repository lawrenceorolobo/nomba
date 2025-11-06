CREATE TABLE merchant (
                          id BIGINT PRIMARY KEY AUTO_INCREMENT,
                          merchant_name VARCHAR(255) NOT NULL,
                          description VARCHAR(255) NOT NULL,
                          api_key VARCHAR(255) UNIQUE NOT NULL,
                          api_secret VARCHAR(255) NOT NULL,
                          created_at DATE
);
