package org.example;

import java.time.DayOfWeek;
import java.time.LocalTime;

public class TimeSlot {
    private final DayOfWeek day;
    private final LocalTime startTime;
    private final LocalTime endTime;
    private final SlotType type;

    public TimeSlot(DayOfWeek day, LocalTime startTime, LocalTime endTime, SlotType type) {
        this.day = day;
        this.startTime = startTime;
        this.endTime = endTime;
        this.type = type;
    }
}
