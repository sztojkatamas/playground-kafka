FROM amazoncorretto:21-alpine
WORKDIR /app
COPY Kafka-PP.jar /app/
COPY entrypoint.sh /app/
RUN chmod a+x /app/entrypoint.sh
ENTRYPOINT ["/app/entrypoint.sh"]