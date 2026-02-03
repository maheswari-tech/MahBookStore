📑 MahBookStore - E-Commerce Platform
MahBookStore is a full-stack e-commerce application for book enthusiasts. It features a robust Spring Boot backend with JWT Authentication and a dynamic React frontend, using XAMPP (MySQL) for persistent data storage.

🚀 Features
User Authentication: Secure Login/Signup using JSON Web Tokens (JWT).

Dynamic Catalog: Browse books with real-time price and detail rendering.

Protected Cart: Secure "Add to Cart" and "Checkout" flows that require user authorization.

Order History: A dedicated dashboard for users to track their successful purchases.

Responsive Design: Built with React-Bootstrap for a seamless experience across devices.

🛠️ Tech Stack
Frontend
React.js (Functional Components, Hooks)

React Router Dom (Client-side Routing)

Axios (API Requests)

Bootstrap (UI Components)

Backend
Java 17+

Spring Boot 3.x

Spring Security (JWT Implementation)

Spring Data JPA (ORM)

MySQL (via XAMPP)

📊 Database Architecture (XAMPP)
The project utilizes complex SQL operations to ensure data integrity and detailed reporting.

Relational Schema
Advanced SQL Operations
To meet academic requirements, the project implements:

Left Joins: To consolidate Book data with Categories.

Subqueries: To filter "Premium" books based on average market price.

Aggregations: To calculate total order revenue per user.

⚙️ Installation & Setup
1. Prerequisites
Install XAMPP

Install Node.js

Install Java JDK 17+

2. Backend Setup
Open XAMPP and start Apache and MySQL.

Go to phpMyAdmin and create a database named mah_bookstore.

Navigate to /backend and update src/main/resources/application.properties with your MySQL credentials.

Run the application using your IDE or command line:

Bash
./mvnw spring-boot:run
3. Frontend Setup
Navigate to the /frontend folder.

Install dependencies:

Bash
npm install
Start the React development server:

Bash
npm start
🔒 Security Implementation
The application uses a Stateless Authentication model:

User logs in; Backend validates credentials and returns a JWT.

JWT is stored in the browser's localStorage.

Frontend attaches the token to the Authorization header as a Bearer token for all protected API calls.
