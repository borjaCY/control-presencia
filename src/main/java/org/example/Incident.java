package org.example;

import java.time.LocalDate;
import java.util.UUID;

public record Incident(UUID id, UUID employeeId,LocalDate date, String description, TypeIncident typeIncident) {
}
