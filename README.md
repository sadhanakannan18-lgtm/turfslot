# TurfSlot
A sports turf booking web app.

## Features
- Login and sign up with BCrypt password hashing
- Player and owner roles
- Slot calendar with booking and cancellation
- Double booking blocked by a database unique constraint
- CSRF protection

## Tech
Java, Spring Boot, Spring Security, Spring Data JPA, MySQL, HTML, CSS, JavaScript

## screenshots
##Login Page
![Login Page](<Screenshot 2026-12-13 152550.png>)
##Booking Page
![Booking Page](<Screenshot 2026-12-13 151739.png>)

## Run locally
1. Run schema.sql in MySQL
2. Set the database username in application.properties
3. Set the DB_PASSWORD environment variable
4. Run: .\mvnw spring-boot:run
5. Open http://localhost:8080/index.html

Owners and turfs are currently added through the API.
