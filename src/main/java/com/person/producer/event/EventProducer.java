package com.person.producer.event;

import com.person.producer.entity.Person;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.kafka.core.KafkaTemplate;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;

@Component
public class EventProducer {
    private final KafkaTemplate<String, Person> kafkaTemplate;
    private final String topic;

    public EventProducer(KafkaTemplate<String, Person> kafkaTemplate, @Value("${spring.kafka.topic.person}") String topic) {
        this.topic = topic;
        this.kafkaTemplate = kafkaTemplate;
    }

    public void send(Person person) throws ExecutionException, InterruptedException, TimeoutException {
        kafkaTemplate.send(topic, UUID.randomUUID().toString(), person).get(5000, TimeUnit.MILLISECONDS);
    }
}
