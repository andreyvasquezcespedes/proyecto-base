#Etapa 1: Construcción de la aplicación
 
# Proporciona un entorno completo para resolver dependencias y compilar el código
FROM maven:3.9.6-eclipse-temurin-21 AS build

# Define el directorio de trabajo dentro del contenedor.
# Todos los comandos siguientes se van a ejecutar en este directorio.
WORKDIR  /app

# Copiamos primero los archivos necesarios para cachear dependencias
COPY pom.xml ./

# Se otorgan permisos de ejecución al wrapper
# Descarga todas las dependencias necesarias para el proyecto.
# Al permitir que docker reutilice esta capa la construcción de imágenes
# será más rápida siempre que los pom no cambien.
RUN mvn -f /app/pom.xml dependency:go-offline -DskipTests --no-transfer-progress
 
# Copia los archivos fuente del servicio gateway.
COPY src ./src
 
# Se realiza la construcción de la aplicación.
RUN mvn clean package spring-boot:repackage -DskipTests --no-transfer-progress
 
# Etapa 2: Imagen final para la ejecución:
 
# Se utiliza una imagen de Java 21 para ejecutar la aplicación.
FROM eclipse-temurin:21-jre 
 
# Crea el usuario cgi en la imagen final para evitar ejecuciónes como root.
# RUN addgroup -S cgi && adduser -S -G cgi cgi 
RUN groupadd --system cgi && useradd --system --create-home --gid cgi cgi

# Define el directorio de trabajo para la ejecucón de la aplicación
WORKDIR /app/
 
# Copia el JAR generado en la etapa de build.
COPY --chown=cgi:cgi --from=build /app/target/*.jar /app/proyecto-base.jar

# Cambia el usuario a cgi antes de ejecutar la aplicación
USER cgi
 
# Expone el puerto del servicio, este debe coincidir con el
# establecido en el CONFIGSERVER y en el application.yml.
EXPOSE ${PROYECTO_BASE_API_INTERNAL_PORT}
 
# Comando para ejecutar la aplicación
ENTRYPOINT ["java", "-jar", "/app/proyecto-base.jar"]