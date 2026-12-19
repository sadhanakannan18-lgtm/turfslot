# TurfSlot
A sports turf booking web app where users can book time slots.

## Features
- User registration and login
- Only owners can add turfs
- Slot booking with a calendar view
- Prevents double booking of the same slot
- Cancel a booking

## Tech
Java, Spring Boot, Spring Security, Spring Data JPA, MySQL, HTML, CSS, JavaScript

## screenshots
Login Page
![Login Page](<Screenshot 2026-12-13 152550.png>)
Booking Pages
![Booking Page](<Screenshot 2026-12-13 151739.png>)

## Run locally
1. Run schema.sql in MySQL
2. Set the database username in application.properties
3. Set the DB_PASSWORD environment variable
4. Run: .\mvnw spring-boot:run
5. Open http://localhost:8080/index.html

Owners and turfs are currently added through the API.
