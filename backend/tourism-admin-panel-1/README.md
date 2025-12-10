# Tourism Admin Panel

## Overview
The Tourism Admin Panel is a Spring Boot application designed for managing content related to a tourism website. It provides functionalities for user management, contact management, and media uploads, including text and images.

## Features
- User authentication (login and registration)
- User management (create, update, delete users)
- Contact management (create and retrieve contacts)
- Media uploads (support for text and image files)

## Technologies Used
- Java 21
- Spring Boot 2.5.4
- MySQL 8.0.25
- Maven for dependency management

## Project Structure
```
tourism-admin-panel
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com
│   │   │       └── parametros
│   │   │           └── extremos
│   │   │               └── tourismadmin
│   │   │                   ├── TourismAdminApplication.java
│   │   │                   ├── controller
│   │   │                   │   ├── AuthController.java
│   │   │                   │   ├── UserController.java
│   │   │                   │   ├── ContactController.java
│   │   │                   │   └── MediaController.java
│   │   │                   ├── service
│   │   │                   │   ├── UserService.java
│   │   │                   │   ├── ContactService.java
│   │   │                   │   └── MediaService.java
│   │   │                   ├── repository
│   │   │                   │   ├── UserRepository.java
│   │   │                   │   ├── ContactRepository.java
│   │   │                   │   └── MediaRepository.java
│   │   │                   ├── model
│   │   │                   │   ├── User.java
│   │   │                   │   ├── Contact.java
│   │   │                   │   └── Media.java
│   │   │                   ├── dto
│   │   │                   │   ├── UserDto.java
│   │   │                   │   └── ContactDto.java
│   │   │                   └── config
│   │   │                       └── WebConfig.java
│   │   └── resources
│   │       ├── application.yml
│   │       ├── static
│   │       │   └── uploads
│   │       └── templates
│   │           └── admin
│   └── test
│       └── java
│           └── com
│               └── parametros
│                   └── extremos
│                       └── tourismadmin
│                           └── TourismAdminApplicationTests.java
├── sql
│   └── create_database.sql
├── pom.xml
├── .gitignore
└── README.md
```

## Database Setup
To set up the MySQL database, execute the SQL script located in the `sql/create_database.sql` file.

## How to Run
1. Clone the repository.
2. Navigate to the project directory.
3. Run `mvn spring-boot:run` to start the application.

## License
This project is licensed under the MIT License.