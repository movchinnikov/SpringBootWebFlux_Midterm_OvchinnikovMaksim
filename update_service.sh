#!/bin/bash
echo "Updating the application service..."
./mvnw clean package -DskipTests
docker-compose up --build -d app
