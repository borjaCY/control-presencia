package software.ulpgc.attendance_tracking.architecture.model;

import java.util.UUID;

public record Card(UUID employeeId, String code, boolean active) {
}
