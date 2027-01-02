package software.ulpgc.attendance_tracking.architecture.model;

import java.time.LocalDate;
import java.util.UUID;

public record Assignment(UUID id, UUID employeeId, UUID timetableId, LocalDate startDate, LocalDate endDate) {
}
