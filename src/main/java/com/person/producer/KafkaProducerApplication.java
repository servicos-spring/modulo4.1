package com.person.producer;

import com.person.producer.event.EventProducer;
import com.person.producer.entity.Person;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import java.time.LocalDate;

@SpringBootApplication
public class KafkaProducerApplication implements CommandLineRunner {
    private final EventProducer producer;

    public KafkaProducerApplication(EventProducer producer) {
        this.producer = producer;
    }

    public static void main(String[] args) {
        SpringApplication.run(KafkaProducerApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        LocalDate birthDate = LocalDate.of(2005, 8, 13);
        producer.send(new Person("test", "João", birthDate, true));
    }
}
