# Imagen base de Java 21
FROM eclipse-temurin:21-jre

# Directorio de trabajo dentro del contenedor
WORKDIR /app

# Copia el JAR generado al contenedor
COPY target/DiscoveryServer-0.0.1-SNAPSHOT.jar app.jar

# Puerto que expone el contenedor
EXPOSE 8761

# Comando para ejecutar el JAR
ENTRYPOINT ["java", "-jar", "app.jar"]