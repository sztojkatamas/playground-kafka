package com.accenture.kafka;

import org.junit.jupiter.api.BeforeAll;
import org.testcontainers.kafka.KafkaContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.utility.DockerImageName;

public abstract class AbstractIntegrationTest {

  @Container
  static final KafkaContainer kafkaContainer;

  static {
    kafkaContainer = new KafkaContainer(DockerImageName.parse("apache/kafka"));
  }

  @BeforeAll
  static void startContainers() {
    kafkaContainer.start();
  }

  protected static String getBootstrapServers() {
    return kafkaContainer.getBootstrapServers();
  }
}
