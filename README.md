Course Management REST API

Project Overview

Course Management REST API is a backend application developed using Java and Spring Boot. It provides RESTful APIs to manage course information.

The application allows users to perform CRUD (Create, Read, Update, Delete) operations on courses.

Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- REST API
- IntelliJ IDEA
- Postman

Features

- Add a new course
- Get all courses
- Get course by ID
- Update course details
- Delete a course
- Store course information in MySQL database

REST API Endpoints

HTTP Method| Endpoint| Description
GET| "/courses"| Get all courses
GET| "/courses/{id}"| Get course by ID
POST| "/courses"| Add a new course
PUT| "/courses/{id}"| Update a course
DELETE| "/courses/{id}"| Delete a course

Database

MySQL is used to store course information.

How to Run the Project

1. Clone the repository.
2. Open the project in IntelliJ IDEA.
3. Configure your MySQL database.
4. Set your database password using the "DB_PASSWORD" environment variable.
5. Run the Spring Boot application.
6. Test the APIs using Postman.

Author
Pratiksha Rathod
