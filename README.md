# User Management Application

This is a full-stack User Management Application with a Spring Boot backend and a React frontend. It allows users to search for user information based on various criteria.

## Table of Contents

- [Features](#features)
- [Technologies Used](#technologies-used)
- [Getting Started](#getting-started)
  - [Prerequisites](#prerequisites)
  - [Backend Setup](#backend-setup)
  - [Frontend Setup](#frontend-setup)
- [API Endpoints](#api-endpoints)
- [Business Logic](#business-logic)
- [Frontend UI/UX](#frontend-uiux)

## Features

- Search users by name (live search with minimum 3 characters).
- Search users by email (exact match, button-triggered).
- Search users by ID (exact match, button-triggered).
- Display search results in a list format with user images, names, and emails.
- Display detailed user information in a card format upon clicking a list item.
- Custom error messages for "Email not present" and "ID not found".
- Modern and clean user interface.

## Technologies Used

### Backend

- **Spring Boot:** Framework for building robust, production-ready Spring applications.
- **Java 21:** Programming language.
- **Maven:** Build automation tool.
- **Spring Data JPA:** For data access and persistence.
- **H2 Database:** In-memory database for development and testing.
- **Hibernate Search:** For full-text search capabilities (used for name search).
- **Lombok:** To reduce boilerplate code (e.g., getters, setters).
- **Springdoc OpenAPI:** For automatic API documentation (Swagger UI).

### Frontend

- **React:** JavaScript library for building user interfaces.
- **JavaScript:** Programming language.
- **CSS:** For styling the application.
- **Fetch API:** For making HTTP requests to the backend.

## Getting Started

### Prerequisites

- Java 21 or higher
- Maven
- Node.js (LTS version recommended)
- npm (comes with Node.js)

### Backend Setup

1.  Navigate to the `dummy/` directory:
    ```bash
    cd dummy
    ```
2.  Build and run the application:
    ```bash
    ./mvnw spring-boot:run
    ```
    The backend will start on `http://localhost:8080`.

3.  Access Backend Tools:
    *   **Swagger UI:** `http://localhost:8080/swagger-ui.html` (for API documentation)
    *   **H2 Console:** `http://localhost:8080/h2-console` (for database access). The H2 database name will be in the Spring Boot application logs. Use username `sa` and a blank password to access the H2 console.

### Frontend Setup

1.  Navigate to the `frontend/product-frontend/` directory:
    ```bash
    cd frontend/product-frontend
    ```
2.  Install dependencies:
    ```bash
    npm install
    ```
3.  Start the development server:
    ```bash
    npm start
    ```
    The frontend application will open in your browser at `http://localhost:3000/`.

## API Endpoints

The backend exposes the following REST API endpoints:

-   **`GET /api/users/search?q={query}`**
    -   **Description:** Searches for users by `firstName`, `lastName`, and `ssn`. Supports partial matches.
    -   **Parameters:** `q` (string) - The search query.
    -   **Returns:** A list of matching `User` objects.

-   **`GET /api/users/{id}`**
    -   **Description:** Finds a specific user by their ID.
    -   **Parameters:** `id` (Long) - The ID of the user.
    -   **Returns:** A single `User` object.

-   **`GET /api/users/email/{email}`**
    -   **Description:** Finds a specific user by their exact email address.
    -   **Parameters:** `email` (string) - The email address of the user.
    -   **Returns:** A single `User` object.

## Business Logic

-   **Data Initialization:** On application startup, the backend fetches user data from `https://dummyjson.com/users` and populates an in-memory H2 database. This data is then indexed by Hibernate Search for efficient full-text searching.
-   **Search by Name:** Utilizes Hibernate Search's full-text capabilities to perform a wildcard search across `firstName`, `lastName`, and `ssn` fields.
-   **Search by Email:** Performs an exact match search on the `email` field.
-   **Search by ID:** Performs an exact match search on the `id` field.
-   **Error Handling:** Custom exceptions are used in the backend for scenarios like "User not found" or "Invalid search query".

## Frontend UI/UX

-   **Search Bar:**
    -   Dynamically updates placeholder text based on the selected search type.
    -   Includes a dropdown to select search type (Name, Email, ID).
    -   A "Search" button is displayed for Email and ID searches.
-   **Search by Name (Live Search):**
    -   Automatically triggers a search when at least 3 characters are typed.
    -   Displays a list of matching user names and emails with their images.
-   **Search by Email & ID (Button-Triggered):**
    -   Requires a button click to initiate the search.
    -   Displays a list of matching results (email or ID with name).
-   **Search Results Display:**
    -   Initially, the screen shows a "Welcome to the User Search!" message.
    -   If a search yields no results, a "No results found" message is displayed.
    -   Clicking on a user in the search results list displays their detailed information in a card format.
-   **User Card:**
    -   Presents comprehensive user details.
    -   Includes a "Back to results" button to return to the search results list.
-   **Styling:**
    -   Modern and clean design using 'Roboto' font.
    -   Consistent color scheme and spacing.
    -   Subtle hover effects on list items.
