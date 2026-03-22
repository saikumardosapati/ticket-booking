-- Content creators (performers/artists)
CREATE TABLE content_creators (
    id         BIGINT AUTO_INCREMENT PRIMARY KEY,
    name       VARCHAR(255) NOT NULL,
    bio        TEXT,
    genre      VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Venues where events are held
CREATE TABLE venues (
    id       BIGINT AUTO_INCREMENT PRIMARY KEY,
    name     VARCHAR(255) NOT NULL,
    address  VARCHAR(500),
    capacity INT NOT NULL
);

-- Events: a content creator performing at a venue
CREATE TABLE events (
    id                BIGINT AUTO_INCREMENT PRIMARY KEY,
    title             VARCHAR(255) NOT NULL,
    content_creator_id BIGINT       NOT NULL,
    venue_id          BIGINT       NOT NULL,
    event_date        TIMESTAMP    NOT NULL,
    price             DECIMAL(10, 2) NOT NULL,
    total_seats       INT          NOT NULL,
    available_seats   INT          NOT NULL,
    status            VARCHAR(50)  NOT NULL DEFAULT 'ACTIVE',
    created_at        TIMESTAMP    DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_event_creator FOREIGN KEY (content_creator_id) REFERENCES content_creators (id),
    CONSTRAINT fk_event_venue   FOREIGN KEY (venue_id)           REFERENCES venues (id)
);

-- Bookings: a customer reserving tickets for an event
CREATE TABLE bookings (
    id               BIGINT AUTO_INCREMENT PRIMARY KEY,
    event_id         BIGINT         NOT NULL,
    customer_name    VARCHAR(255)   NOT NULL,
    customer_email   VARCHAR(255)   NOT NULL,
    number_of_tickets INT           NOT NULL,
    total_amount     DECIMAL(10, 2) NOT NULL,
    status           VARCHAR(50)    NOT NULL DEFAULT 'CONFIRMED',
    booked_at        TIMESTAMP      DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_booking_event FOREIGN KEY (event_id) REFERENCES events (id)
);

-- Individual seats assigned to a booking
CREATE TABLE booked_seats (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    booking_id  BIGINT      NOT NULL,
    seat_number VARCHAR(20) NOT NULL,
    CONSTRAINT fk_seat_booking FOREIGN KEY (booking_id) REFERENCES bookings (id)
);