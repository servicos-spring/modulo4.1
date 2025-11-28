package com.person.producer.entity;

import java.time.LocalDate;

public record Person (
        String id,
        String name,
        LocalDate birthDate,
        boolean active
) {
}
