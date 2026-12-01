package com.shiftclaimer.ecercise5v1;

/** A bookable space (meeting room or seminar room). */
public class Room {
    private final String name;
    private final String type;
    private final int capacity;

    public Room(String name, String type, int capacity) {
        this.name = name;
        this.type = type;
        this.capacity = capacity;
    }

    public String getName() { return name; }
    public String getType() { return type; }
    public int getCapacity() { return capacity; }
}
