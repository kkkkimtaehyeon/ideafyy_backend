# Stage 1 (Build Stage) - Maven
FROM eclipse-temurin:17-jdk AS build
WORKDIR /app

# 빌드 파일 복사
COPY mvnw .
COPY .mvn/ .mvn/
COPY pom.xml .

# 소스 코드 복사
COPY src/ src/

# 실행 권한 부여
RUN chmod +x ./mvnw

# Maven으로 빌드
RUN ./mvnw package -DskipTests

# ---
# Stage 2 (Runtime Stage) - (Gradle과 동일하지만, JAR 경로만 다름)
FROM eclipse-temurin:17-jre
WORKDIR /app

# Maven은 target/ 폴더에 JAR을 생성합니다.
COPY --from=build /app/target/*.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-Dspring.profiles.active=prod", "-jar", "app.jar"]