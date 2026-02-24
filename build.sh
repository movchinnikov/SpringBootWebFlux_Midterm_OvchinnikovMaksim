#!/bin/bash
echo "Building the application and starting all services..."
./mvnw clean package -DskipTests
docker-compose up --build -d
