FROM gradle:8.14.3-jdk17 AS builder
USER root
COPY . .
ARG apiVersion
RUN gradle --no-daemon -PapiVersion=${apiVersion} build

FROM eclipse-temurin:17-jre
ENV JAVA_TOOL_OPTIONS="-XX:+ExitOnOutOfMemoryError"
COPY --from=builder /home/gradle/build/libs/fint-adapter-felles-kodeverk-*.jar /data/fint-adapter-felles-kodeverk.jar
ENTRYPOINT ["java", "-jar", "/data/fint-adapter-felles-kodeverk.jar"]
