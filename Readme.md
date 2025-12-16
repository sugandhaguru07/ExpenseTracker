Overview:

This project is a backend Expense Tracker application built using Spring Boot and MySQL. It helps users record, manage, and analyze their daily expenses while ensuring secure access through JWT-based authentication. The application exposes REST APIs that can be integrated with any frontend or client such as Postman.


Features:

1. User registration and login with JWT authentication
2. Secure CRUD operations for expenses
3. Category-based expense tracking
4. Date-wise expense management
5. Weekly and monthly expense reports
6. Email notifications for overspending using Spring Mail
7. Clean layered architecture (Controller, Service, Repository)


Core Technologies Used:

Java, Spring Boot, Spring Security (JWT), Spring Data JPA, MySQL, Java Mail Sender, Maven


Development Tools:

Eclipse IDE, Lombok, Postman, Git & GitHub


Project Structure:

Controller Layer – Handles REST API requests
Service Layer – Contains business logic and calculations
Repository Layer – Database interaction using JPA
Entity Layer – Domain models mapped to database tables


How It Works:

Users can register and log in to receive a JWT token. This token is required to access protected APIs. Expenses are stored with category and date information. The application calculates weekly and monthly totals and sends an email alert when monthly spending exceeds a predefined limit.


Running the Project:

1. Create a MySQL database
2. Update database and mail credentials in application.properties
3. Run the project as a Spring Boot application
4. Test APIs using Postman


Email Alert:

Overspending alerts are sent automatically using Spring Mail when the monthly expense limit is crossed.