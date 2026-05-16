# Build Stage
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
COPY settings.xml .
COPY src ./src
RUN mvn -s settings.xml package -DskipTests

# Run Stage
FROM tomcat:10-jdk17
# Remove default webapps to avoid conflicts
RUN rm -rf /usr/local/tomcat/webapps/*
# Copy war as ROOT.war so it handles requests at the root context path "/"
COPY --from=build /app/target/*.war /usr/local/tomcat/webapps/ROOT.war
EXPOSE 8080
CMD ["catalina.sh", "run"]
