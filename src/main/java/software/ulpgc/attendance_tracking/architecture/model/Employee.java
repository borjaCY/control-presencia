package software.ulpgc.attendance_tracking.architecture.model;

import java.util.UUID;

public record Employee(UUID id, String name, String surname, EmployeeType type) {
}
