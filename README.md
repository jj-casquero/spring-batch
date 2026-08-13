# Legacy User Data Migration - Spring Batch

## Functional Description
This project implements a robust ETL (Extract, Transform, Load) pipeline using Spring Boot and Spring Batch. It is designed to migrate user data from a legacy system to a modernized database architecture. The application leverages a chunk-oriented processing model to efficiently handle large volumes of data in memory without causing heap overflows. 

The pipeline consists of three main phases:
1. **ItemReader**: Simulates the extraction of user records from a legacy database.
2. **ItemProcessor**: Applies business rules and transformations, such as normalizing email addresses to lowercase and updating the user status to `MIGRATED`.
3. **ItemWriter**: Handles the insertion of the processed records into the target system (currently simulating the write operation via console output).

## Prerequisites
To run this project, ensure you have the following installed on your system:
* Java Development Kit (JDK) 17 or higher
* Apache Maven 3.8+ 
* Git (Optional, for cloning the repository)

## Project Execution
Since this project does not currently rely on containerization (Docker), it can be executed directly via standard Java and Maven commands.

### Running with Java / Maven
1. Open a terminal and navigate to the root directory of the project.
2. Compile and package the application:
   ```bash
   mvn clean install
   ```
3. Run the Spring Boot application:
   ```bash
   mvn spring-boot:run
   ```
   Alternatively, run the generated JAR file:
   ```bash
   java -jar target/batch-migration-0.0.1-SNAPSHOT.jar
   ```

*Upon successful execution, you will see the logs detailing the chunk processing and a success message indicating the Batch Migration Job is complete.*

## Endpoints Table
| HTTP Method | Endpoint | Description |
| ----------- | -------- | ----------- |
| N/A | N/A | *This is a headless Spring Batch application. It does not expose REST API endpoints. The job is triggered on application startup.* |

## Usage and Common Scripts
Below are some common commands used during the development and maintenance of this project:

* **Clean and compile the project:**
  `mvn clean compile`
* **Run unit tests:**
  `mvn test`
* **Package the application bypassing tests:**
  `mvn package -DskipTests`

## Project Architecture and Structure
The application follows a clean, domain-centric architecture tailored for Spring Batch jobs.

### Component Architecture
* **Job & Step Architecture:** The `migrationJob` consists of `step1`, which processes data in chunks of 10. If a record within the chunk fails, the transaction scope ensures data integrity.
* **Domain Model:** Utilizes Java Records (`User.java`) for immutable, thread-safe data transfer objects across the pipeline.

### Directory Structure
```text
.
├── pom.xml
├── src
│   └── main
│       ├── java
│       │   └── com
│       │       └── migration
│       │           └── batch
│       │               ├── MigrationApplication.java     # Application Bootstrap
│       │               ├── config
│       │               │   └── BatchConfig.java          # Batch Job, Steps, Reader, Processor, Writer beans
│       │               └── model
│       │                   └── User.java                 # Immutable Domain Model (Record)
│       └── resources
```
