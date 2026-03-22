-- Central persons table shared by customers and content creators
CREATE TABLE persons (
    id         BIGINT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(255) NOT NULL,
    last_name  VARCHAR(255) NOT NULL,
    email      VARCHAR(255) NOT NULL UNIQUE,
    phone      VARCHAR(50),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Link content creators to persons and capture what type of content they produce
ALTER TABLE content_creators ADD COLUMN person_id    BIGINT      NULL;
ALTER TABLE content_creators ADD COLUMN content_type VARCHAR(100) NULL;
ALTER TABLE content_creators ADD CONSTRAINT fk_creator_person FOREIGN KEY (person_id) REFERENCES persons (id);

-- Replace inline customer fields in bookings with a reference to persons
ALTER TABLE bookings ADD COLUMN person_id BIGINT NULL;
ALTER TABLE bookings ADD CONSTRAINT fk_booking_person FOREIGN KEY (person_id) REFERENCES persons (id);
ALTER TABLE bookings DROP COLUMN customer_name;
ALTER TABLE bookings DROP COLUMN customer_email;