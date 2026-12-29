package org.example;

import java.util.List;
import java.util.UUID;

public class Timetable {
    private final UUID id;
    private final String name;
    private final TypeTimetable type;
    private final List<TimeSlot> slots;

    public Timetable(UUID id, String name, TypeTimetable type, List<TimeSlot> slots) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.slots = slots;
    }
}
