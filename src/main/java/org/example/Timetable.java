package org.example;

import java.util.List;
import java.util.UUID;

public record Timetable(UUID id, String name, TypeTimetable type, List<TimeSlot> slots) {
}
