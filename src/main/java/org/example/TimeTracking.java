package org.example;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public record TimeTracking(UUID id, UUID employeeId, LocalDateTime timestamp, TypeTimeTracking type, Origin origin) {

}
