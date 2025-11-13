# Dockerfile for Backend (Java Servlet Application)
#
# This Dockerfile builds the Maven project and deploys it to Tomcat.
#
# STAGES:
# 1. Maven Build Stage: Compiles and packages the application as a WAR file
# 2. Tomcat Runtime Stage: Deploys the WAR file to Tomcat

# Stage 1: Maven Build
FROM maven:3.8.7-eclipse-temurin-11 AS build

# Set working directory
WORKDIR /app

# Copy pom.xml first (for better Docker layer caching)
# If pom.xml hasn't changed, Docker will use cached layers
COPY pom.xml .

# Download dependencies (cached unless pom.xml changes)
RUN mvn dependency:go-offline -B

# Copy source code
COPY src ./src

# Build the application (creates WAR file)
RUN mvn clean package -DskipTests

# Stage 2: Tomcat Runtime
FROM tomcat:9.0.82-jre11

# Set working directory
WORKDIR /usr/local/tomcat

# Remove default Tomcat webapps (we'll deploy our own)
RUN rm -rf webapps/*

# Copy the WAR file from build stage to Tomcat webapps directory
# Tomcat automatically deploys WAR files placed in webapps/
COPY --from=build /app/target/*.war webapps/ROOT.war

# Create a directory for Tomcat logs
RUN mkdir -p logs

# Expose Tomcat port (default is 8080)
EXPOSE 8080

# Environment variables for database connection
# These will be set by docker-compose.yml
ENV DB_HOST=mysql-db
ENV DB_PORT=3306
ENV DB_NAME=demo
ENV DB_USER=root
ENV DB_PASS=root

# Start Tomcat
# Note: docker-compose.yml uses depends_on to ensure MySQL starts first
# Tomcat will wait for MySQL to be ready before accepting connections
CMD ["catalina.sh", "run"]

