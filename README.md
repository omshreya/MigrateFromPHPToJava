# Stock Spring Boot Application

A Spring Boot 3.x REST API application for managing MRF stock data with H2 database persistence.

## Technology Stack

- **Java 21** - Latest LTS Java version
- **Spring Boot 3.3.3** - Modern Spring framework
- **Spring Data JPA** - Object-relational mapping
- **H2 Database** - Lightweight, file-based database
- **Lombok** - Reduce boilerplate code
- **Maven** - Build and dependency management
- **Jackson** - JSON processing

## Project Structure

```
stock-spring-boot/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/empower/stock/
│   │   │       ├── StockApplication.java (Main entry point)
│   │   │       ├── controller/ (REST endpoints)
│   │   │       ├── service/ (Business logic)
│   │   │       ├── repository/ (Data access)
│   │   │       ├── entity/ (JPA entities)
│   │   │       ├── dto/ (Data transfer objects)
│   │   │       ├── exception/ (Custom exceptions)
│   │   │       └── config/ (Configuration classes)
│   │   └── resources/
│   │       └── application.properties (Application config)
│   └── test/
│       └── java/ (Test classes)
├── pom.xml (Maven configuration)
└── README.md
```

## Prerequisites

- Java 21 or higher
- Maven 3.8.0 or higher

## Getting Started

### 1. Clone the repository
```bash
cd /Users/shreya.patil/Empower/stock-spring-boot
```

### 2. Build the project
```bash
mvn clean install
```

### 3. Run the application
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## Configuration

### Application Properties

Key configurations in `application.properties`:

- **Database URL**: `jdbc:h2:file:./data/stockdb` (file-based)
- **H2 Console**: Enabled at `http://localhost:8080/h2-console`
- **JPA DDL Auto**: Set to `update` (automatically creates/updates schema)
- **Logging Level**: DEBUG for application, INFO for framework

### Switch to In-Memory Database

To use in-memory H2 database (for testing), update `application.properties`:

```properties
spring.datasource.url=jdbc:h2:mem:testdb;MODE=MySQL
```

## H2 Console Access

After running the application, access H2 Console at:
- **URL**: `http://localhost:8080/h2-console`
- **JDBC URL**: `jdbc:h2:file:./data/stockdb;MODE=MySQL;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE`
- **Username**: `sa`
- **Password**: (empty)

## API Endpoints

(Will be implemented in next phases)

- `GET /api/company` - Get company information
- `GET /api/stocks` - List all stocks
- `POST /api/stocks` - Create new stock
- `GET /api/stocks/{month}` - Get stock by month
- `PUT /api/stocks/{month}` - Update stock
- `DELETE /api/stocks/{month}` - Delete stock

## Maven Commands

### Clean and Build
```bash
mvn clean install
```

### Run Application
```bash
mvn spring-boot:run
```

### Run Tests
```bash
mvn test
```

### Generate JAR
```bash
mvn clean package
```

### Run JAR
```bash
java -jar target/stock-spring-boot-1.0.0.jar
```

## Database

### File-Based H2 Database

Data is persisted to `./data/stockdb.h2.db` file in the project directory.

### Automatic Schema Creation

Spring Boot automatically creates/updates the database schema based on your JPA entities using Hibernate.

## Logging

Application logs are output to console with the following levels:

- **Root**: INFO
- **Application (com.empower.stock)**: DEBUG
- **Spring Web**: DEBUG
- **Hibernate SQL**: DEBUG

## Development

### IDE Setup

1. **IntelliJ IDEA**
   - Open the project
   - Maven dependencies will be downloaded automatically
   - Project SDK should be set to Java 21

2. **Visual Studio Code**
   - Install Extension Pack for Java
   - Install Spring Boot Extension Pack

## Troubleshooting

### Issue: H2 Database file not found
- Ensure the `./data` directory exists or will be created
- Check file permissions

### Issue: Port 8080 already in use
- Change port in `application.properties`: `server.port=8081`

### Issue: Maven dependencies not downloading
- Run: `mvn clean install -U`

## Next Steps

1. Create JPA Entity classes (Company, Stock)
2. Create Spring Data JPA Repositories
3. Implement Service layer with business logic
4. Create REST Controllers with endpoints
5. Add exception handling with @ControllerAdvice
6. Implement data migration from JSON
7. Add comprehensive tests

## License

This project is part of the Empower initiative.
