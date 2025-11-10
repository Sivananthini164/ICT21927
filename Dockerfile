# Step 1: Use an official Java runtime as a parent image
FROM mcr.microsoft.com/openjdk/jdk:21-ubuntu





# Step 2: Set the working directory inside the container
WORKDIR /app

# Step 3: Copy Maven build output (JAR file) to the container
COPY target/student-management.jar app.jar

# Step 4: Expose the application port
EXPOSE 8080

# Step 5: Run the application
ENTRYPOINT ["java", "-jar", "app.jar"]
