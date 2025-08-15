package com.accenture.kafka;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.clients.consumer.ConsumerRecords;
import org.apache.kafka.clients.consumer.KafkaConsumer;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.Collections;
import java.util.Properties;
import java.util.concurrent.ConcurrentLinkedDeque;

@Slf4j
@Service
public class SimpleConsumer {
  private final Properties props = new Properties();
  private volatile boolean shouldRun = true;
  private Thread consumerThread;
  private ConcurrentLinkedDeque<ConsumerRecord<String, String>> recordList = new ConcurrentLinkedDeque<>();

  public SimpleConsumer(KafkaConfigProperties kafkaConfig) {
    props.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, kafkaConfig.getServer());
    props.put(ConsumerConfig.GROUP_ID_CONFIG, "my-group");
    props.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class.getName());
    props.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class.getName());
    props.put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, "earliest");
  }

  @PostConstruct
  public void startListening() {
    consumerThread = new Thread(this::consume, "KafkaConsumerThread");
    consumerThread.start();
    log.info("Starting consumer thread...");
  }

  private void consume() {
    try (KafkaConsumer<String, String> consumer = new KafkaConsumer<>(props)) {
      consumer.subscribe(Collections.singletonList("my-topic"));
      log.info("Subscribed to topic 'my-topic'");

      while (shouldRun) {
        ConsumerRecords<String, String> records = consumer.poll(Duration.ofMillis(100));
        records.forEach(rec ->
        {
          recordList.add(rec);
          log.info("Consumed: {}", rec.value());
        });

      }
    } catch (Exception e) {
      log.error("An error occurred during consumption", e);
    }
    log.info("Consumer loop has stopped.");
  }

  public int getNumberOfConsumedItems() {
    return recordList.size();
  }

  @PreDestroy
  public void stopListening() {
    log.info("Received shutdown signal. Stopping consumer...");
    this.shouldRun = false;
    try {
      if (consumerThread != null) {
        consumerThread.join(5000);
      }
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
    }
  }
}
