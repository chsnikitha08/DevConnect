# DevConnect API

A RESTful backend application built using Java, Spring Boot, Spring Data JPA, and PostgreSQL. DevConnect allows developers to manage their profiles and projects through REST APIs.

## Tech Stack

- Java 17
- Spring Boot
- Spring Data JPA
- Hibernate
- PostgreSQL
- Maven
- REST APIs

## Features

### Developer Management

- Create a developer profile.
- Retrieve all developers.
- Retrieve a developer by ID.
- Search developers by skill.
- Replace an existing developer profile.
- Partially update developer details.
- Track developer experience and active project count.

### Project Management

- Create a project.
- Retrieve all projects.
- Retrieve a project by ID.
- Search projects by technology/skill.
- Retrieve projects by developer ID.
- Replace an existing project.
- Partially update project details.
- Associate projects with developers and skills.

## Database Configuration

This project uses PostgreSQL.

Create a database and configure the following properties in `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/devconnecta
spring.datasource.username=YOUR_DB_USERNAME
spring.datasource.password=YOUR_DB_PASSWORD
spring.datasource.driver-class-name=org.postgresql.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

Replace the database username and password with your local PostgreSQL credentials.

## Running the Application

Clone the repository:

```bash
git clone https://github.com/chsnikitha08/DevConnect.git
cd DevConnect
```

Run the application:

```bash
./mvnw spring-boot:run
```

The application runs at:

`http://localhost:8080`

## API Endpoints

### Developer APIs

| Method | Endpoint                               | Description                |
| ------ | -------------------------------------- | -------------------------- |
| POST   | `/api/v1/developers`                   | Create developer           |
| GET    | `/api/v1/developers`                   | Get all developers         |
| GET    | `/api/v1/developers/{id}`              | Get developer by ID        |
| GET    | `/api/v1/developers/search?skill=Java` | Search by skill            |
| PUT    | `/api/v1/developers/{id}`              | Replace developer          |
| PATCH  | `/api/v1/developers/{id}`              | Partially update developer |

### Project APIs

| Method | Endpoint                             | Description               |
| ------ | ------------------------------------ | ------------------------- |
| POST   | `/api/v1/projects`                   | Create project            |
| GET    | `/api/v1/projects`                   | Get all projects          |
| GET    | `/api/v1/projects/{id}`              | Get project by ID         |
| GET    | `/api/v1/projects/search?skill=Java` | Search projects by skill  |
| GET    | `/api/v1/projects/developers/{id}`   | Get projects by developer |
| PUT    | `/api/v1/projects/{id}`              | Replace project           |
| PATCH  | `/api/v1/projects/{id}`              | Partially update project  |

## Project Request Example

```json
{
  "projectTitle": "Portfolio Website",
  "description": "Personal developer portfolio",
  "githubUrl": "https://github.com/username/portfolio",
  "ownerId": 1,
  "techStackIds": [1]
}
```

## DTO Design

The API uses Data Transfer Objects (DTOs) to control request and response data.

- Request DTOs handle incoming data.
- Response DTOs expose selected fields.
- Related entities are represented using IDs and bounded summaries.
- Entity objects are not directly exposed through API responses.

## Testing

Run the test suite using:

```bash
./mvnw clean test
```

API endpoints were tested using `curl` and HTTP response codes and JSON responses were verified.

## Author

Snikitha
