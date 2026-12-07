Task Manager REST API

Overview:

A RESTful API built with Java and Spring Boot that allows users to create, retrieve, update and delete tasks.

This project was developed to practise Java programming, object-oriented programming and REST API development.


Technologies used:

Java 21

Spring Boot

Maven

Spring Web

REST APIs

Postman


Features:

Retrieve all tasks

Retrieve a task by its ID

Create new tasks

Update existing tasks

Delete tasks

Automatically assign unique task IDs

Return appropriate HTTP status codes


API endpoints:

GET /api/tasks – Retrieve all tasks.

GET /api/tasks/{id} – Retrieve a specific task by its ID.

POST /api/tasks – Create a new task.

PUT /api/tasks/{id} – Update an existing task.

DELETE /api/tasks/{id} – Delete a task.


Running the project:

Clone this repository.

Open the project in an IDE such as Apache NetBeans.

Ensure Java 21 is installed.

Build the project using Maven.

Run TaskmanagerApplication.java.

The API will be available at http://localhost:8080.


Data storage:

This version uses in-memory storage. Task data is cleared when the application restarts.


Future improvements:

PostgreSQL database integration

Input validation

Unit and integration testing

Improved error handling
