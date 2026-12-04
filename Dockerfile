FROM eclipse-temurin:21-jdk AS builder
WORKDIR /app
COPY Palindrome.java .
RUN javac Palindrome.java

FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=builder /app/Palindrome.class .
CMD ["java", "Palindrome"]
