-- Read model CQRS query side (MySQL) : table customers
CREATE TABLE IF NOT EXISTS customers (
    customer_id   VARCHAR(36)   NOT NULL,
    name          VARCHAR(255)  NOT NULL,
    email         VARCHAR(255)  NOT NULL,
    address_street     VARCHAR(255) NULL,
    address_city       VARCHAR(255) NULL,
    address_postal_code VARCHAR(32) NULL,
    address_country    VARCHAR(255) NULL,
    status        VARCHAR(32)   NOT NULL,
    created_at    TIMESTAMP     NULL,
    updated_at    TIMESTAMP     NULL,
    PRIMARY KEY (customer_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Idempotence event handling (optionnel)
CREATE TABLE IF NOT EXISTS processed_events (
    event_id      VARCHAR(255)  NOT NULL,
    event_type    VARCHAR(255)  NOT NULL,
    processed_at  TIMESTAMP     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (event_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
