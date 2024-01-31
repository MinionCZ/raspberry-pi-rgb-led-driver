FROM openjdk:8-jre-alpine
COPY ./build/libs/MamSemestral-all.jar semestral.jar
CMD ["java", "-jar", "semestral.jar"]
