# =============== STAGE 1: JAR BUILDER ===============
FROM maven:3.9.4-eclipse-temurin-17-alpine AS builder
WORKDIR /app
COPY pom.xml .
RUN mvn dependency:go-offline
COPY src ./src
RUN mvn clean package -DskipTests

# =============== STAGE 2: CUSTOM JRE BUILDER ===============
FROM eclipse-temurin:17-alpine AS jre-builder
# ¡ACÁ ESTÁ LA MAGIA!
# Usamos "jlink" para crear un entorno de ejecución de Java (JRE) MUTILADO.
# Solo incluye los submódulos estrcitamente necesarios para Spring Boot,
# comprimido al Nivel 2 y borrando cabeceras e información de debug.
RUN $JAVA_HOME/bin/jlink \
    --add-modules java.base,java.logging,java.naming,java.desktop,java.management,java.security.jgss,java.instrument,java.sql,jdk.unsupported,jdk.naming.dns,jdk.crypto.ec \
    --strip-debug \
    --no-man-pages \
    --no-header-files \
    --compress=2 \
    --output /custom-jre

# =============== STAGE 3: FINAL "ULTRA LIGERA" ===============
FROM alpine:3.19

# Definimos que nuestro Java va a ser el JRE enano que hicimos en STAGE 2
ENV JAVA_HOME=/jre
ENV PATH="${JAVA_HOME}/bin:${PATH}"

# Lo copiamos desde la etapa jre-builder
COPY --from=jre-builder /custom-jre $JAVA_HOME

WORKDIR /app

# Políticas de seguridad: Usuario no administrador
RUN addgroup -S appgroup && adduser -S appuser -G appgroup
USER appuser

COPY --from=builder /app/target/*.jar /app/app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
