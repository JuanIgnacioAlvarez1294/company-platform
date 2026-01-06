# Cambiamos a 17 para coincidir con tu pom.xml
FROM eclipse-temurin:17-jdk-alpine

WORKDIR /app

# Asegúrate de que el nombre del .jar coincida con lo que genera tu Maven
COPY target/auth-service-0.0.1-SNAPSHOT.jar app.jar

# Exponemos el puerto del microservicio
EXPOSE 8081

# Ejecutamos con una propiedad extra para asegurar que Java maneje bien la red de Docker
ENTRYPOINT ["java", "-Djava.security.egd=file:/dev/./urandom", "-jar", "app.jar"]