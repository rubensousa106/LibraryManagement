# Library Management System


## About This Project
This is a personal project developed to practice object-oriented programming (OOP) concepts in Java.
The goal was to design a modular and extensible system simulating a real-world library environment.

## Project Overview
The system was designed and implemented individually, focusing on:
- Applying OOP principles (inheritance, abstraction, polymorphism)
- Structuring a clean and scalable project architecture
- Practicing exception handling and validation

## Project Structure
```
LibraryManagement/
── pom.xml
── AGENTS.md
── src/
   ├── main/
   │   ├── java/
   │   │   └── org/example/
   │   │       ├── Main.java
   │   │       ├── exception/
   │   │       │   └── ItemUnavailableException.java
   │   │       ├── model/
   │   │       │   ├── Book.java
   │   │       │   ├── Ebook.java
   │   │       │   ├── Employee.java
   │   │       │   ├── LibraryItem.java
   │   │       │   ├── Loan.java
   │   │       │   ├── Loanable.java
   │   │       │   ├── Magazine.java
   │   │       │   ├── Person.java
   │   │       │   └── User.java
   │   │       ├── service/
   │   │       │   └── Library.java
   │   │       └── util/
   │   │           └── Validador.java
   │   └── resources/
   └── test/
       └── java/
           └── model/
               └── BookTest.java

```

## Frameworks and Technologies
- **Language**: Java
- **Build Tool**: Maven
- **Testing Framework**: JUnit 
- **IDE**: JetBrains IntelliJ IDEA (compatible)
- **Version Control**: Git 

## Project Versions
- **Java**: 11 or higher (recommended)
- **Maven**: 3.6 or higher
- **Project Version**: To be defined in pom.xml

## How to Run

### Prerequisites
Ensure you have installed:
- Java Development Kit (JDK) 11 or higher
- Maven 3.6 or higher

### Build
```bash
mvn clean compile
```

### Run Tests
```bash
mvn test
```

### Run the Application
```bash
mvn exec:java -Dexec.mainClass="org.example.Main"
```

Or compile and run directly:
```bash
mvn compile
java -cp target/classes org.example.Main
```

### Package
```bash
mvn package
```

## Tests

### Test Location
Tests are located in: `src/test/java/model/`

### Available Tests
- `BookTest.java` - Tests for the Book class

### Run All Tests
```bash
mvn test
```

### Run Specific Test
```bash
mvn test -Dtest=BookTest
```

## Key Components

### Package Structure
- **org.example**: Main package
- **org.example.model**: Data models and entity classes
- **org.example.service**: Business logic and services
- **org.example.exception**: Custom exceptions
- **org.example.util**: Utility classes

### Core Classes

#### Model Classes
- **Book.java**: Represents physical books with author and ISBN.
- **Ebook.java**: Represents electronic books.
- **Magazine.java**: Represents magazines.
- **LibraryItem.java**: Base interface/class for all library items.
- **Loanable.java**: Interface for items that can be loaned out.
- **Loan.java**: Represents a loan transaction.
- **User.java**: Represents library users, extends Person.
- **Employee.java**: Represents library staff members, extends Person.
- **Person.java**: Base class for User and Employee with common attributes.

#### Service Classes
- **Library.java**: Core service class handling library operations like borrowing and returning items.

#### Utility Classes
- **Validador.java**: Utility class for validation of data.

#### Exception Classes
- **ItemUnavailableException.java**: Exception thrown when a requested item is unavailable.

#### Entry Point
- **Main.java**: Application entry point.

## Detailed Component Descriptions

### LibraryItem
- **Type**: Base class/interface
- **Purpose**: Provides common structure for all library items
- **Properties**: id, title, publicationYear
- **Responsibilities**: Define the contract for library items

### Book
- **Type**: Model class
- **Extends**: LibraryItem
- **Implements**: Loanable
- **Properties**: author, isbn (in addition to inherited properties)
- **Methods**: borrowItem(), loanItem(), and getter/setter methods
- **Purpose**: Represents physical books in the library

### Ebook
- **Type**: Model class
- **Extends**: LibraryItem
- **Purpose**: Represents digital versions of books

### Magazine
- **Type**: Model class
- **Extends**: LibraryItem
- **Purpose**: Represents magazine items in the library

### Person
- **Type**: Base class
- **Properties**: id, nome (name)
- **Purpose**: Provide common structure for User and Employee

### User
- **Type**: Model class
- **Extends**: Person
- **Properties**: userNumber
- **Purpose**: Represents library customers/members

### Employee
- **Type**: Model class
- **Extends**: Person
- **Purpose**: Represents library staff members

### Loan
- **Type**: Model class
- **Purpose**: Represents a loan transaction between user and library item
- **Associations**: User, LibraryItem

### Loanable
- **Type**: Interface
- **Methods**: borrowItem(), loanItem()
- **Purpose**: Define the contract for loanable items

### Library
- **Type**: Service class
- **Methods**: borrowItem(), returnItem(), and other library management operations
- **Purpose**: Orchestrate library operations and business logic
- **Dependencies**: Uses Item, User, Loan, and validation utilities

### Validador
- **Type**: Utility class
- **Purpose**: Provide validation functions for data integrity
- **Methods**: Static validation methods for common validations

### ItemUnavailableException
- **Type**: Custom exception
- **Extends**: Exception
- **Purpose**: Thrown when attempting to borrow an unavailable item

## Development Approach

### Best Practices
- Follow clean code principles
- Use meaningful variable and method names
- Implement proper encapsulation with access modifiers
- Use composition over inheritance where applicable
- Handle exceptions explicitly

### Code Style
- Use consistent indentation (4 spaces or 1 tab)
- Follow Java naming conventions (camelCase for variables/methods, PascalCase for classes)
- Add comments for complex logic
- Use JavaDoc for public methods

### Testing Requirements
- Basic unit tests were implemented using JUnit to validate core functionalities.

## Key Learnings
During this project, I focused on:
- Designing reusable abstractions (LibraryItem, Loanable)
- Implementing custom exception handling
- Structuring a layered architecture (model, service, util)
- Writing cleaner and more maintainable Java code



## Common Maven Commands

| Command | Description |
|---------|-------------|
| `mvn clean` | Delete target directory |
| `mvn compile` | Compile source code |
| `mvn test` | Run tests |
| `mvn package` | Create JAR file |
| `mvn clean install` | Clean, compile, test, and install |
| `mvn -DskipTests` | Skip tests during build |

## Notes
- The application is currently in development
- Test coverage should be expanded as the project grows

