# SpringBootWebFlux Midterm - Maksim Ovchinnikov

This is a Spring Boot WebFlux application acting as the midterm project. It uses MongoDB as its primary database.

## Prerequisites

Before running the project, make sure you have the following installed on your machine:

1. **Java Development Kit (JDK) 21**: Required to compile and run the Spring Boot application.
2. **Docker & Docker Compose**: Required to spin up the containerized MongoDB instance.
3. **Maven**: Optional (the project includes a Maven wrapper `mvnw` which can be used instead).
4. **Postman**: For importing and testing the API collection endpoints.

## How to Run

1. **Start the Database (MongoDB)**  
   The project includes a `docker-compose.yml` file to easily spin up MongoDB. Open your terminal in the project root directory and run:
   ```bash
   docker-compose up -d mongodb
   ```
   This will start MongoDB on port `27017` in the background. *(Alternatively, you can run `docker-compose up -d` to start both the application and the database in Docker).*

2. **Run the Application Locally**  
   You can start the Spring Boot application using the provided Maven wrapper (`mvnw`). Run the following command in your terminal:
   - **macOS/Linux:**
     ```bash
     ./mvnw spring-boot:run
     ```
   - **Windows:**
     ```cmd
     mvnw.cmd spring-boot:run
     ```
   
   The application will start locally on port **8084**.

## How to Import the Postman Collection

The project includes a Postman collection to test the available REST API endpoints.

1. Open **Postman**.
2. Click on the **"Import"** button located at the top-left corner of the Postman interface.
3. Select the **"File"** tab (or just drag and drop the file).
4. Choose the `Midterm_Postman_Collection.json` file located in the root folder of this project.
5. Click **"Import"**.
6. You will now see the `Midterm_Postman_Collection` in your Postman Collections sidebar. You can use these pre-made HTTP requests to test the running application.