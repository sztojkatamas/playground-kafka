package com.accenture.kafka;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class SimpleConsumerTest extends AbstractIntegrationTest {

  @Autowired private SimpleConsumer simpleConsumer;
  @Autowired private SimpleProducer simpleProducer;

  @DynamicPropertySource
  static void setProperties(DynamicPropertyRegistry registry) {
    registry.add("simplekafka.server", AbstractIntegrationTest::getBootstrapServers); // Override the entry in application-test.yml because the testcontainers have dynamic ports
  }

  @Test
  @Timeout(10)
  void test() throws InterruptedException {
    assertTrue(simpleConsumer.getNumberOfConsumedItems() == 0);

    for (int numberOfLetters = 0; numberOfLetters < 100; numberOfLetters++) {
      simpleProducer.sendMessage("Test message " + numberOfLetters);
    }
    Thread.sleep(200);
    assertEquals(100, simpleConsumer.getNumberOfConsumedItems());
  }

}