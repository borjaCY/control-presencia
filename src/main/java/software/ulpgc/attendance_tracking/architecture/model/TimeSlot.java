package software.ulpgc.attendance_tracking.architecture.model;

import java.time.DayOfWeek;
import java.time.LocalTime;

public record TimeSlot(DayOfWeek day, LocalTime startTime, LocalTime endTime, SlotType type) {
}
