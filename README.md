# playground-kafka
Playing with Kafka, LocalStack and K6.

# Building the application

Since the unit test are using testcontainers, you need to have Docker or Podman running.
```bash
gradlew build
```
If you wish to build the application without running the tests, you can use:
```bash
gradlew assemble
```
# About testcontainers
Further information about testcontainers can be found here: https://testcontainers.com/modules/

# Running the application
To simulate a Kafka dependency, start the compose file in the environment folder.
You can start the container using Docker (Podman) Compose:
```bash
cd environment
docker compose up -d
cd ..
```
It will create a network layer `kafkanet` that will be used by other components.

After that, you can run the application using the following command:
```bash
java -jar build\libs\Kafka-PP.jar
```
# Dockerizing the application
To build the Docker image, you can use the following commands:
```bash
cd docker
cp ../build/libs/Kafka-PP.jar .
docker build -t kafkapp:latest .
```
## Running the Dockerized application
The `--name` parameter should match with the host name in line 23 in the file `/k6/testscript.js`.  
The `SIMPLEKAFKA_SERVER` environment variable should match the Kafka service in the `/environment/docker-compose.yml` file.
```bash
docker run -dit --name kafkaapp --network kafkanet -e SIMPLEKAFKA_SERVER=kafka:9092 -p 8088:8088 kafkapp:latest
```

# Running stress tests
To run the stress tests, you can use K6. Read more about k6 here: https://grafana.com/docs/k6/latest/   
Find a simple example in the `k6` folder.  
To run the test, you can use the following command:

Linux:
```bash
cd k6
docker run --rm --network kafkanet -v $PWD:/app -w /app grafana/k6 run testscript.js
```

Windows:
```bash
cd k6
docker run --rm --network kafkanet -v %CD%:/app -w /app grafana/k6 run testscript.js
```