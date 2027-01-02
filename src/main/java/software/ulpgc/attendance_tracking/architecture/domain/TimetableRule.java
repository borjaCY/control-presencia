package software.ulpgc.attendance_tracking.architecture.domain;

import software.ulpgc.attendance_tracking.architecture.model.TimeSlot;
import software.ulpgc.attendance_tracking.architecture.model.Timetable;

import java.time.LocalDate;
import java.util.List;

public interface TimetableRule {
    List<TimeSlot> slotsOn(Timetable timetable, LocalDate date);
}
