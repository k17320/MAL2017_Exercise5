package com.shiftclaimer.ecercise5v1;

/** One booking (or booking request) for a room. */
public class Booking {

    public enum Status { PENDING, APPROVED, REJECTED, CANCEL_REQUESTED }

    private final String roomName;
    private final TimeSlot slot;
    private final String owner;
    private Status status;

    public Booking(String roomName, TimeSlot slot, String owner, Status status) {
        this.roomName = roomName;
        this.slot = slot;
        this.owner = owner;
        this.status = status;
    }

    public String getRoomName() { return roomName; }
    public TimeSlot getSlot() { return slot; }
    public String getOwner() { return owner; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }
}
