FROM eclipse-temurin:21-jdk-alpine

# Establece el directorio de trabajo en /app
WORKDIR /app

# Copia el archivo JAR de la aplicación al contenedor
COPY build/libs/*.jar app.jar

# Expone el puerto en el que la aplicación Spring Boot escucha
EXPOSE 7443

# Comando de entrada para ejecutar la aplicación Spring Boot
ENTRYPOINT ["java", "-jar", "app.jar", "--spring.profiles.active=prod"]
