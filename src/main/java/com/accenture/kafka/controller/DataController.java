package com.accenture.kafka.controller;

import com.accenture.kafka.SimpleProducer;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
public class DataController {

  private SimpleProducer kafkaSender;

  private DataController(SimpleProducer simpleProducer) {
    this.kafkaSender = simpleProducer;
  }

  @PostMapping("/data")
  public String handleData(@RequestBody String requestBody) {
    log.info("Received POST request body:");
    log.info(requestBody);
    kafkaSender.sendMessage(requestBody);
    return "Successfully received data: " + requestBody;
  }
}
