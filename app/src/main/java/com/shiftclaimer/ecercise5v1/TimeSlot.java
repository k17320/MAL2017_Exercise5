package com.shiftclaimer.ecercise5v1;

import java.util.Locale;

/** A one-hour booking slot: a date label plus a start time. Immutable. */
public class TimeSlot {
    private final String date;   // e.g. "Tue 18 Nov"
    private final int hour;      // 0-23
    private final int minute;

    public TimeSlot(String date, int hour, int minute) {
        this.date = date;
        this.hour = hour;
        this.minute = minute;
    }

    public String getDate() { return date; }
    public int getHour() { return hour; }
    public int getMinute() { return minute; }

    private int startMinutes() { return hour * 60 + minute; }

    public String startText() { return format(hour, minute); }

    public String endText() { return format((hour + 1) % 24, minute); }

    /** e.g. "2:00 PM - 3:00 PM" */
    public String rangeText() { return startText() + " - " + endText(); }

    /** e.g. "Tue 18 Nov, 2:00 PM" */
    public String labelText() { return date + ", " + startText(); }

    /** Two one-hour slots overlap when they are on the same date and start less than 60 minutes apart. */
    public boolean overlaps(TimeSlot other) {
        return date.equals(other.date) && Math.abs(startMinutes() - other.startMinutes()) < 60;
    }

    private static String format(int hour24, int minute) {
        int hour12 = (hour24 % 12 == 0) ? 12 : hour24 % 12;
        String suffix = hour24 < 12 ? "AM" : "PM";
        return hour12 + ":" + String.format(Locale.ENGLISH, "%02d", minute) + " " + suffix;
    }
}
