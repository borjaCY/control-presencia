package org.example;

import java.util.UUID;

public record Card(UUID employeeId, String code, boolean active) {
}
