# Employee Management System

A Spring Boot based Employee Management System supporting mandatory CRUD operations with soft delete functionality.

## Tech Stack
- Java 17
- Spring Boot 3.5.9
- Spring Data JPA
- MySQL
- Maven
- Embedded Tomcat

## Features
- Add Employee
- Fetch Employee by ID
- Fetch All Active Employees
- Update Employee
- Soft Delete Employee (Status = INACTIVE)
- Unique Email Validation

## Employee Fields
- ID
- Name
- Email (Unique)
- Department
- Salary
- Status (ACTIVE / INACTIVE)

## Database Configuration
Update `application.properties` with your MySQL credentials:

spring.datasource.url=jdbc:mysql://localhost:3306/ems_db  
spring.datasource.username=root  
spring.datasource.password=YOUR_PASSWORD  

## API Endpoints

### Add Employee
POST `/api/employees`

### Get Employee by ID
GET `/api/employees/{id}`

### Get All Active Employees
GET `/api/employees/active`

### Update Employee
PUT `/api/employees/{id}`

### Delete Employee (Soft Delete)
DELETE `/api/employees/{id}`

## Testing
- APIs tested using Browser (GET requests)
- Data inserted directly into MySQL
- Hibernate auto-creates tables

## How to Run
1. Clone the repository
2. Configure MySQL
3. Run `EmployeeManagementApplication`
4. Access APIs on `http://localhost:8080`

## Author
Mohammad Shahbaz
