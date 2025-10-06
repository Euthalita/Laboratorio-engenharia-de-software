FROM maven:3.9.6-eclipse-temurin-17 AS build

WORKDIR /app

# Copia arquivos do projeto para o container
COPY ./face-detection/pom.xml .
COPY ./face-detection/src ./src


#COPY pom.xml .
#COPY src ./src


# Compila e empacota a aplicação
RUN mvn clean package -DskipTests

# Etapa final - apenas com o JDK
FROM eclipse-temurin:17-jdk

WORKDIR /app

# Copia o JAR construído da etapa anterior
COPY --from=build /app/target/*.jar app.jar

# Expondo a porta do Spring Boot (por padrão 8080)
EXPOSE 8080

# Comando para rodar o app
CMD ["java", "-jar", "app.jar"]

