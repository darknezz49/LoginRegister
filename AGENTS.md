# Agent Guidance - LoginRegister

## Developer Commands
- Build project: `./mvnw package`
- Run tests: `./mvnw test`
- Clean build: `./mvnw clean`

## Tech Stack
- Java 8
- Maven
- Jakarta Servlet API (6.1.0)
- JUnit 5 (5.13.2)

## Project Structure
- **Controller**: `src/main/java/com/example/loginregister/controller` (Servlets)
- **Service**: `src/main/java/com/example/loginregister/service` (Business Logic)
- **Web Pages**: `src/main/webapp` (JSPs)
- **Packaging**: WAR file generated in `target/`

## Conventions
- Follow the existing Service/ServiceImpl pattern for business logic.
- Servlets are used as entry points for HTTP requests.
