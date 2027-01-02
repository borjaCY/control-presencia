package software.ulpgc.attendance_tracking.architecture.model;

import java.util.List;
import java.util.UUID;

public record Timetable(UUID id, String name, TypeTimetable type, List<TimeSlot> slots) {
}
