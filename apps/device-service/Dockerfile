# this stage will be rebuilt only when build.gradle is changed
FROM gradle:9.9-jdk25-alpine AS deps

# /home/gradle/.gradle in parent Gradle Docker image is defined as volume and is erased after each image layer
RUN mkdir -p /gradle_cache
ENV GRADLE_USER_HOME /gradle_cache

WORKDIR /app

COPY build.gradle settings.gradle ./

# /dev/null for skipping errors
RUN gradle clean build --no-daemon > /dev/null 2>&1 || true


# --------------------------------------------------
FROM gradle:9.9-jdk25-alpine AS build

COPY --from=deps /gradle_cache /home/gradle/.gradle

WORKDIR /app

COPY src ./src
COPY build.gradle settings.gradle ./

RUN gradle bootJar -i --stacktrace --no-daemon


# --------------------------------------------------
FROM eclipse-temurin:25-jre-alpine AS runner

WORKDIR /app

COPY --from=build /app/build/libs/device-service*.jar ./device-service.jar

EXPOSE 8083

CMD [ "java", "-jar", "device-service.jar" ]
