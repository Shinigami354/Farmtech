FROM eclipse-temurin:17-jdk

WORKDIR /app

COPY src ./src
COPY tests ./tests
COPY lib ./lib

RUN javac -cp "lib/junit-4.13.2.jar:lib/hamcrest-core-1.3.jar" src/*.java tests/*.java

ENTRYPOINT ["java", "-cp", ".:src:tests:lib/junit-4.13.2.jar:lib/hamcrest-core-1.3.jar"]
CMD ["TestRunner"]
