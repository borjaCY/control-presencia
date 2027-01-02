package software.ulpgc.attendance_tracking.architecture.model;

import java.time.LocalDateTime;
import java.util.UUID;

public record TimeTracking(UUID id, UUID employeeId, LocalDateTime timestamp, TypeTimeTracking type, Origin origin) {

}
