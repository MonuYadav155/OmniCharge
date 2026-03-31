FROM maven:3.9.9-eclipse-temurin-21 AS build

WORKDIR /build

COPY pom.xml ./
COPY ApiGateway ./ApiGateway
COPY UserService ./UserService
COPY PaymentService ./PaymentService
COPY RechargeService ./RechargeService
COPY OperatoraService ./OperatoraService
COPY NotificationService ./NotificationService
COPY ConfigServer ./ConfigServer
COPY DiscoveryServer ./DiscoveryServer

RUN mvn -B -DskipTests package

FROM eclipse-temurin:21-jre-alpine

RUN apk add --no-cache \
    bash \
    curl \
    supervisor \
    openssl \
    netcat-openbsd

RUN mkdir -p /app/services /app/logs /app/supervisor

COPY --from=build /build/DiscoveryServer/target/*.jar /app/services/
COPY --from=build /build/ConfigServer/target/*.jar /app/services/
COPY --from=build /build/ApiGateway/target/*.jar /app/services/
COPY --from=build /build/UserService/target/*.jar /app/services/
COPY --from=build /build/NotificationService/target/*.jar /app/services/
COPY --from=build /build/PaymentService/target/*.jar /app/services/
COPY --from=build /build/RechargeService/target/*.jar /app/services/
COPY --from=build /build/OperatoraService/target/*.jar /app/services/

COPY startup.sh /app/
COPY supervisord.conf /app/supervisor/

RUN chmod +x /app/startup.sh

ENV DB_HOST=localhost
ENV DB_PORT=5432
ENV DB_NAME=omnicharge
ENV DB_USER=postgres
ENV DB_PASSWORD=
ENV JAVA_OPTS="-Xms128m -Xmx400m -XX:+UseSerialGC -XX:MaxMetaspaceSize=192m -XX:+ExitOnOutOfMemoryError"

EXPOSE 8080 8081 8082 8083 8084 8085 8086 8087 8761 8888

HEALTHCHECK --interval=30s --timeout=10s --start-period=120s --retries=3 \
    CMD curl -f http://localhost:8080/actuator/health || exit 1

CMD ["/app/startup.sh"]
