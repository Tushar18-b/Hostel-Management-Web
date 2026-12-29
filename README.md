# Nestora – Hostel Management Web

Nestora is a Java-based web application designed to simplify hostel administration and daily management operations.

## Features

- Admin Login and Authentication
- Dashboard
- Student Management
- Room Management
- Student Attendance
- Annual Fee Management
- Fee Payment History and Receipts
- Employee Management
- Employee Attendance
- Employee Payroll
- Employee Advance Management
- Hostel Settings and Password Management

## Technology Stack

- Java 21
- JSP and Jakarta Servlets
- JDBC
- MySQL
- HTML5, CSS3 and JavaScript
- Apache Tomcat 10
- Maven
- IntelliJ IDEA

## Architecture

The application follows an MVC-style structure:

- Controller – Handles HTTP requests using Servlets.
- DAO – Handles database operations.
- Model – Represents application data.
- Filter – Handles authentication.
- Util – Contains database connectivity.
- Webapp – Contains JSP pages and frontend resources.

## Database

MySQL is used as the database.

Database connection supports environment variables:

- DB_URL
- DB_USERNAME
- DB_PASSWORD

## Running Locally

1. Install JDK 21, Maven, MySQL and Apache Tomcat 10.
2. Create a MySQL database named `hostel`.
3. Configure database connection settings.
4. Build the project:

   `mvn clean package`

5. Deploy the generated WAR file from the `target` directory to Tomcat.
6. Start Tomcat and open the application in your browser.

## Project Status

Developed as a practical Java web application project.

## Author

Tushar Bombatkar