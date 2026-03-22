# Project Description

## Overview

Ticket Master is a RESTful event-management backend built with Spring Boot. It allows clients to discover events by filtering on content creator, date range, and city, and models the full lifecycle of an event — from the venue and creator through to customer bookings and individual seat assignments.

## Domain Model

| Entity           | Purpose                                                                 |
|------------------|-------------------------------------------------------------------------|
| `Person`         | Shared identity record for both customers and content creators          |
| `ContentCreator` | A performer or artist linked to a `Person`, with a genre and content type |
| `Venue`          | A physical location (name, address, city, capacity)                     |
| `Event`          | A content creator appearing at a venue on a specific date               |
| `Booking`        | A reservation made by a `Person` for one or more tickets to an event    |
| `BookedSeat`     | An individual seat within a booking                                     |

## Key Features

- **Event search** with flexible, composable filters (creator name, date range, city)
- **Person-centric identity** — customers and content creators share the `persons` table, avoiding duplicate contact data
- **Content type tagging** on creators (e.g. musician, comedian, speaker)
- **Seat-level booking** tracking via the `booked_seats` table
- **N+1 prevention** via `@EntityGraph` on the event repository

## Scope & Constraints

- The database is H2 in-memory; data does not persist across restarts.
- The API is read-oriented (search/query). Write endpoints are not yet exposed.
- Authentication and authorisation are not implemented.
