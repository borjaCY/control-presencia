package org.example;

import java.util.UUID;

public record Employee(UUID id, String name, String surname, EmployeeType type) {
}
