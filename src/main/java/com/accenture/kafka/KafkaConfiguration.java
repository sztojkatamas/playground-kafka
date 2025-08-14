package com.accenture.kafka;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(KafkaConfigProperties.class)
class KafkaConfiguration {
}

@Data
@ConfigurationProperties(prefix = "simplekafka")
class KafkaConfigProperties {
  private String server;
}
