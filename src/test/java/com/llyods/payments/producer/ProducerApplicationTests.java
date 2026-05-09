package com.llyods.payments.producer;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.kafka.test.context.EmbeddedKafka;
import org.springframework.test.context.TestPropertySource;

@SpringBootTest
@EmbeddedKafka(
    partitions = 1, 
    controlledShutdown = true,
    brokerProperties = { "listeners=PLAINTEXT://localhost:9092", "port=9092" }
)
@TestPropertySource(properties = {
    "spring.kafka.bootstrap-servers=${spring.embedded.kafka.brokers}",
    "spring.kafka.consumer.auto-offset-reset=earliest"
})
class ProducerApplicationTests {
    
}